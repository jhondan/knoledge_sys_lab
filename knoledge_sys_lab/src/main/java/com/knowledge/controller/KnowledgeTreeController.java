package com.knowledge.controller;


import com.knowledge.dto.SubjectTreeDTO;
import com.knowledge.service.SubjectTreeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/tree")
public class KnowledgeTreeController {
    @Autowired
    private SubjectTreeService treeService;

    /**
     * 获取学科知识库树形数据
     * 前端Tree组件直接调用
     */
    @GetMapping("/knowledge")
    public List<SubjectTreeDTO> getKnowledgeTree() {
        return treeService.getKnowledgeTree();
    }
}
