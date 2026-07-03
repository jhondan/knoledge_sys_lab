package com.knowledge.service;


import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

@Service
public class DoubaoApiService {
	@Value("${doubao.api.key}")
    private String apiKey;
    @Value("${doubao.api.model}")
    private String modelId;
    @Value("${doubao.api.endpoint}")
    private String apiUrl;
    
    


    public JSONObject getStockFullInfo(String stockCode) {
        String prompt = """
	你是A股权威数据专家，根据A股代码【%s】，返回该股票全部22个字段的纯净JSON，不要任何解释、markdown标记。
	字段列表：
	1.plate：板块(主板/创业板/科创板/北交所)
	2.company_full_name：公司全称
	3.english_name：英文名称
	4.registered_address：注册地址
	5.a_stock_code：A股代码（必须=%s，6位，前后0保留）
	6.a_stock_short_name：A股简称
	7.a_stock_list_date：上市日期 YYYY-MM-DD
	8.a_stock_total_capital：总股本(股，纯数字)
	9.a_stock_float_capital：流通股本(股，纯数字)
	10.b_stock_code：B股代码 无则null
	11.b_stock_short_name：B股简称 null
	12.b_stock_list_date：B股上市日期 null
	13.b_stock_total_capital：0
	14.b_stock_float_capital：0
	15.region：地区(华东/华南/华北/西南/西北/东北/华中)
	16.province：省份
	17.city：城市
	18.industry：申万行业
	19.company_website：官网
	20.is_unprofitable：1=未盈利 0=盈利
	21.has_voting_rights_difference：1/0
	22.has_vie_structure：1/0
	要求：无数据填null，数字类填0，日期严格格式。
     """.formatted(stockCode, stockCode);	

        JSONObject body = new JSONObject();
        body.put("model", modelId);
        body.put("temperature", 0.1);
        body.put("messages", new JSONObject[]{
                JSONObject.of("role", "user", "content", prompt)
        });
        String jsonBody = body.toString();

        HttpURLConnection conn = null;
        try {
            URL url = new URL(apiUrl);
            conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setConnectTimeout(20000);
            conn.setReadTimeout(20000);
            conn.setDoOutput(true);
            conn.setRequestProperty("Content-Type", "application/json;charset=UTF-8");
            conn.setRequestProperty("Authorization", "Bearer " + apiKey);

            try (OutputStreamWriter out = new OutputStreamWriter(conn.getOutputStream(), StandardCharsets.UTF_8)) {
                out.write(jsonBody);
                out.flush();
            }

            int responseCode = conn.getResponseCode();
            if (responseCode != 200) throw new RuntimeException("API响应码异常：" + responseCode);

            StringBuilder sb = new StringBuilder();
            try (BufferedReader br = new BufferedReader(
                    new InputStreamReader(conn.getInputStream(), StandardCharsets.UTF_8))) {
                String line;
                while ((line = br.readLine()) != null) sb.append(line);
            }

            JSONObject respJson = JSON.parseObject(sb.toString());
            String aiText = respJson.getJSONObject("choices")
                    .getJSONObject("message")
                    .getString("content").trim();
            aiText = aiText.replace("```json", "").replace("```", "").trim();
            return JSON.parseObject(aiText);

        } catch (Exception e) {
            System.err.println("股票" + stockCode + " API调用失败：" + e.getMessage());
            return fallbackData(stockCode);
        } finally {
            if (conn != null) conn.disconnect();
        }
    }

    private JSONObject fallbackData(String stockCode) {
        JSONObject obj = new JSONObject();
        obj.put("plate", null);
        obj.put("company_full_name", null);
        obj.put("english_name", null);
        obj.put("registered_address", null);
        obj.put("a_stock_code", stockCode);
        obj.put("a_stock_short_name", null);
        obj.put("a_stock_list_date", null);
        obj.put("a_stock_total_capital", 0);
        obj.put("a_stock_float_capital", 0);
        obj.put("b_stock_code", null);
        obj.put("b_stock_short_name", null);
        obj.put("b_stock_list_date", null);
        obj.put("b_stock_total_capital", 0);
        obj.put("b_stock_float_capital", 0);
        obj.put("region", null);
        obj.put("province", null);
        obj.put("city", null);
        obj.put("industry", null);
        obj.put("company_website", null);
        obj.put("is_unprofitable", 0);
        obj.put("has_voting_rights_difference", 0);
        obj.put("has_vie_structure", 0);
        return obj;
    }
}
