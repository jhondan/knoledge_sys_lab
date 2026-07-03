package com.knowledge.controller;



import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.knowledge.dto.KnowledgeBaseDTO;
import com.knowledge.service.KnowledgeCollectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/knowledge")
public class KnowledgeController {
    @Autowired
    private KnowledgeCollectService service;

    // 接口1：第一步 —— 只采集基础信息（书名/理论名、作者、时代）入库
    @PostMapping("/collect/basic")
    public String collectBasic() throws Exception {
        return service.collectBasicAll();
    }

    // 接口2：第二步 —— 根据ID，补齐完整核心理论
    @PostMapping("/fill/{id}")
    public String fillDetail(@PathVariable Long id) throws Exception {
        return service.fillDetailById(id);
    }
    
 // 接口2-1：全自动批量补齐所有未完成理论（核心新增）
    @PostMapping("/fill/all")
    public String fillAll() throws Exception {
        return service.fillAllUnfinished();
    }


    // 接口3：独立分页查询接口 —— 按学科分页查核心知识库
    // subjectId:1哲学 2科学 3政治 4经济
    @GetMapping("/page")
    public Page<KnowledgeBaseDTO> page(
            @RequestParam Integer subjectId,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize
    ){
        return service.pageQuery(subjectId, pageNum, pageSize);
    }
}
