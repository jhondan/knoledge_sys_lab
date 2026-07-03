package com.knowledge.util;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.knowledge.dto.BasicCollectDTO;

import com.knowledge.dto.FillDetailDTO;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class DoubaoApiClient {

    @Value("${doubao.api.endpoint}")
    private String apiUrl;

    @Value("${doubao.api.key}")
    private String apiKey;

    @Value("${doubao.api.model}")
    private String model;
    
   

    // 第一步：只采集【理论/书名、作者、时代】
    public List<BasicCollectDTO> collectBasicInfo(String subject) throws Exception {
        String prompt = """
		你是四层认知框架分析师。
		请采集【%s】领域**全部核心理论、学派、定律、著作名称**，不写分析、不写总结，只输出基础信息。
		只返回纯JSON数组，每条3个字段：
		1.book_name：理论/书籍全称
		2.author：作者/学派
		3.publish_time：时代/世纪
		禁止多余文字、解释。
		""".formatted(subject);

        return callApi(prompt,"1").toJavaList(BasicCollectDTO.class);
    }

    // 第二步：根据理论名，补齐完整核心理论 + 四层解读
    public FillDetailDTO fillTheoryDetail(String theoryName) throws Exception {
        String prompt = """
		你是四层认知框架理论分析师。
		针对理论：【%s】
		输出纯JSON对象，4个字段：
		1.theory_category：学派/定律/范式/原理/思想/经济模型
		2.core_theory_analysis：深度分析不限字数
		3.core_theory_summary：总结不限字数
		4.layer_interpret：四层传导解读不限字数，写清层级、向上向下传导、闭环作用
		5.source_address:全文地址或电子档下载地址
		禁止多余文字。
		""".formatted(theoryName);

        JSONArray arr = callApi(prompt,"2");
        System.out.println("解析数据--- " + arr.toString());
    

     // 关键修复：清洗非法字符、换行、多余引号
        String content =arr
                .getJSONObject(0)
                .getJSONObject("message")
                .getString("content")
                .trim();
        content = content.replace("```json", "").replace("```", "").replaceAll("\\n", "")
                .replaceAll("\\r", "")
                .replaceAll("\\\\\"", "\"").trim();
        System.out.println("✅豆包返回content--- " + content);
        
        return JSON.parseObject(content, FillDetailDTO.class);
    }

    // 原生 HttpURLConnection 统一请求（已修复泛型报错）
    private JSONArray callApi(String prompt,String flag) throws Exception {
        // 正确构造豆包API请求体（不再用singletonMap嵌套）
        Map<String, Object> msg = new HashMap<>();
        msg.put("role", "user");
        msg.put("content", prompt);

        List<Map<String, Object>> messages = new ArrayList<>();
        messages.add(msg);

        Map<String, Object> body = new HashMap<>();
        body.put("model", model);
        body.put("temperature", 0.1);
        body.put("max_tokens", 81920);
        body.put("messages", messages);

        String reqBody = JSON.toJSONString(body);

        // 原生 POST 请求
        URL url = new URL(apiUrl);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("POST");
        conn.setConnectTimeout(300000);
        conn.setReadTimeout(300000);
        conn.setDoOutput(true);
        conn.setRequestProperty("Content-Type", "application/json; charset=utf-8");
        conn.setRequestProperty("Authorization", "Bearer " + apiKey);

        // 写入请求体
        try (OutputStreamWriter out = new OutputStreamWriter(conn.getOutputStream(), StandardCharsets.UTF_8)) {
            out.write(reqBody);
            out.flush();
        }

        // 读取响应
        int code = conn.getResponseCode();
        if (code != 200) {
            throw new RuntimeException("豆包API请求失败，响应码：" + code);
        }

        StringBuilder sb = new StringBuilder();
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(conn.getInputStream(), StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) {
                sb.append(line);
            }
        }
        conn.disconnect();

        // 解析返回
        String raw = sb.toString();
        System.out.println("✅豆包返回--- " + raw);
        
        var root = JSON.parseObject(raw);
        if(flag.equals("1")) {
        	 String content = root.getJSONArray("choices")
                     .getJSONObject(0)
                     .getJSONObject("message")
                     .getString("content")
                     .trim();
             content = content.replace("```json", "").replace("```", "").trim();
             System.out.println("✅豆包返回content--- " + content);
             return JSON.parseArray(content);
        }else {
        	 
             return root.getJSONArray("choices");
        }  
    }
    
 
}