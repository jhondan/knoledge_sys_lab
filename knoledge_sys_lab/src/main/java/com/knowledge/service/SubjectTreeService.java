package com.knowledge.service;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.knowledge.dto.KnowledgeBaseTreeDTO;
import com.knowledge.dto.SubjectTreeDTO;
import com.knowledge.entity.KnowledgeBase;
import com.knowledge.entity.SubjectDict;
import com.knowledge.mapper.KnowledgeBaseMapper;
import com.knowledge.mapper.SubjectDictMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SubjectTreeService {
    @Autowired
    private SubjectDictMapper subjectDictMapper;
    @Autowired
    private KnowledgeBaseMapper knowledgeBaseMapper;

    /**
     * 获取学科+知识库完整树形数据（前端Tree组件专用）
     */
    public List<SubjectTreeDTO> getKnowledgeTree() {
        // 1. 查询所有分类，按sort_no升序
        LambdaQueryWrapper<SubjectDict> subjectWrapper = new LambdaQueryWrapper<>();
        subjectWrapper.orderByAsc(SubjectDict::getSortNo);
        List<SubjectDict> subjectList = subjectDictMapper.selectList(subjectWrapper);

        // 2. 查询所有未删除知识库
        LambdaQueryWrapper<KnowledgeBase> kbWrapper = new LambdaQueryWrapper<>();
        kbWrapper.eq(KnowledgeBase::getDelFlag, 0);
        List<KnowledgeBase> allKbList = knowledgeBaseMapper.selectList(kbWrapper);

        // 3. 组装树形结构
        return subjectList.stream().map(subject -> {
            SubjectTreeDTO treeDto = new SubjectTreeDTO();
            treeDto.setId(subject.getId());
            treeDto.setSubjectName(subject.getSubjectName());
            treeDto.setSortNo(subject.getSortNo());

            // 筛选当前分类下的知识库，转为子节点DTO
            List<KnowledgeBaseTreeDTO> childList = allKbList.stream()
                    .filter(kb -> kb.getSubjectId().equals(subject.getId()))
                    .map(kb -> {
                        KnowledgeBaseTreeDTO child = new KnowledgeBaseTreeDTO();
                        child.setId(kb.getId());
                        child.setBookName(kb.getBookName());
                        child.setAuthor(kb.getAuthor());
                        child.setCollectStatus(kb.getCollectStatus());
                        child.setTheoryCategory(kb.getTheoryCategory());
                        return child;
                    }).collect(Collectors.toList());
            treeDto.setChildren(childList);
            return treeDto;
        }).collect(Collectors.toList());
    }
}
