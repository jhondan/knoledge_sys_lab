package com.knowledge.service;



import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.knowledge.dto.BasicCollectDTO;
import com.knowledge.dto.FillDetailDTO;
import com.knowledge.dto.KnowledgeBaseDTO;
import com.knowledge.entity.KnowledgeBase;
import com.knowledge.entity.SubjectDict;
import com.knowledge.mapper.KnowledgeBaseMapper;
import com.knowledge.mapper.SubjectDictMapper;
import com.knowledge.util.DoubaoApiClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class KnowledgeCollectService {
    @Autowired
    private DoubaoApiClient apiClient;
    @Autowired
    private SubjectDictMapper subjectDictMapper;
    @Autowired
    private KnowledgeBaseMapper kbMapper;

    private final List<String> SUBJECT_LIST = Arrays.asList("哲学","科学","政治","经济");

    // ========== 第一步：只采集基础信息（书名/理论名+作者+时代）入库 ==========
    @Transactional
    public String collectBasicAll() throws Exception {
        Map<String, Integer> subjectMap = subjectDictMapper.selectList(null).stream()
                .collect(Collectors.toMap(SubjectDict::getSubjectName, SubjectDict::getId));

        for (String sub : SUBJECT_LIST) {
            List<BasicCollectDTO> basicList = apiClient.collectBasicInfo(sub);
            Integer sid = subjectMap.get(sub);

            for (BasicCollectDTO dto : basicList) {
                String uniqueKey = dto.getBook_name() + "_" + dto.getAuthor();
                LambdaQueryWrapper<KnowledgeBase> wrapper = new LambdaQueryWrapper<>();
                wrapper.eq(KnowledgeBase::getUniqueKey, uniqueKey);
                long count = kbMapper.selectCount(wrapper);

                if (count == 0) {
                    KnowledgeBase kb = new KnowledgeBase();
                    kb.setSubjectId(sid);
                    kb.setBookName(dto.getBook_name());
                    kb.setAuthor(dto.getAuthor());
                    kb.setPublishTime(dto.getPublish_time());
                    kb.setUniqueKey(uniqueKey);
                    kb.setCollectStatus(0); // 仅基础信息
                    kb.setDelFlag(0);
                    kbMapper.insert(kb);
                }
            }
        }
        return "✅ 第一步基础信息采集完成：仅入库理论名/书名、作者、时代";
    }

    // ========== 第二步：根据ID补齐核心理论详情 ==========
    @Transactional
    public String fillDetailById(Long id) throws Exception {
        KnowledgeBase kb = kbMapper.selectById(id);
        if (kb == null || kb.getCollectStatus() == 1) {
            return "已存在完整数据，无需重复补齐";
        }

        FillDetailDTO detail = apiClient.fillTheoryDetail(kb.getBookName());
        kb.setTheoryCategory(detail.getTheory_category());
        kb.setCoreTheoryAnalysis(detail.getCore_theory_analysis());
        kb.setCoreTheorySummary(detail.getCore_theory_summary());
        kb.setLayerInterpret(detail.getLayer_interpret());
        kb.setSourceAddress(detail.getSource_address());
        kb.setCollectStatus(1); // 标记为完整
        kbMapper.updateById(kb);
        return "✅ ID:" + id + " 核心理论补齐完成";
    }
 // ========== 第二步：自动循环补齐所有未完成的核心理论（不用传ID，全自动） ==========
//    @Transactional
    public String fillAllUnfinished() throws Exception {
        // 查询所有 仅基础信息、未补齐 的数据 collect_status = 0
        LambdaQueryWrapper<KnowledgeBase> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(KnowledgeBase::getCollectStatus, 0)
               .eq(KnowledgeBase::getDelFlag, 0);

        List<KnowledgeBase> unfinishedList = kbMapper.selectList(wrapper);
        if (unfinishedList.isEmpty()) {
            return "✅ 暂无需要补齐的理论，全部已完成";
        }

        int successCount = 0;
        // 自动循环每一条，逐个补齐
        for (KnowledgeBase kb : unfinishedList) {
            try {
                FillDetailDTO detail = apiClient.fillTheoryDetail(kb.getBookName());
                kb.setTheoryCategory(detail.getTheory_category());
                kb.setCoreTheoryAnalysis(detail.getCore_theory_analysis());
                kb.setCoreTheorySummary(detail.getCore_theory_summary());
                kb.setLayerInterpret(detail.getLayer_interpret());
                kb.setSourceAddress(detail.getSource_address());
                kb.setCollectStatus(1); // 标记为已完成
                kbMapper.updateById(kb);
                successCount++;
            } catch (Exception e) {
                // 单条失败不中断整体，记录日志
                System.err.println("❌ ID:" + kb.getId() + " 补齐失败：" + e.getMessage());
                continue;
            }
        }

        return "✅ 批量补齐完成，总数：" + unfinishedList.size() + "，成功：" + successCount;
    }

 
    // ========== 独立分页查询接口：按学科分页查核心知识 ==========
    public Page<KnowledgeBaseDTO> pageQuery(Integer subjectId, Integer pageNum, Integer pageSize) {
        Page<KnowledgeBase> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<KnowledgeBase> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(KnowledgeBase::getSubjectId, subjectId)
                .eq(KnowledgeBase::getDelFlag, 0)
                .orderByAsc(KnowledgeBase::getId);

        Page<KnowledgeBase> kbPage = kbMapper.selectPage(page, wrapper);

        // 转换为DTO返回
        List<KnowledgeBaseDTO> dtoList = kbPage.getRecords().stream().map(kb->{
            KnowledgeBaseDTO dto = new KnowledgeBaseDTO();
            dto.setId(kb.getId());
            dto.setSubjectId(kb.getSubjectId());
            dto.setBookName(kb.getBookName());
            dto.setAuthor(kb.getAuthor());
            dto.setPublishTime(kb.getPublishTime());
            dto.setTheoryCategory(kb.getTheoryCategory());
            dto.setCoreTheoryAnalysis(kb.getCoreTheoryAnalysis());
            dto.setCoreTheorySummary(kb.getCoreTheorySummary());
            dto.setLayerInterpret(kb.getLayerInterpret());
            dto.setCollectStatus(kb.getCollectStatus());
            dto.setSourceAddress(kb.getSourceAddress());
            return dto;
        }).collect(Collectors.toList());

        Page<KnowledgeBaseDTO> resultPage = new Page<>();
        resultPage.setRecords(dtoList);
        resultPage.setTotal(kbPage.getTotal());
        resultPage.setCurrent(pageNum);
        resultPage.setSize(pageSize);
        return resultPage;
    }
}
