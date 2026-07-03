package com.knowledge.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("knowledge_base")
public class KnowledgeBase {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Integer subjectId;
    private String bookName;
    private String author;
    private String publishTime;
    private String theoryCategory;
    private String coreTheoryAnalysis;
    private String coreTheorySummary;
    private String layerInterpret;
    private String sourceApi;
    private String uniqueKey;
    private Integer collectStatus; // 0=仅基础 1=完整
    private Integer delFlag;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private String sourceAddress;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Integer getSubjectId() {
		return subjectId;
	}
	public void setSubjectId(Integer subjectId) {
		this.subjectId = subjectId;
	}
	public String getBookName() {
		return bookName;
	}
	public void setBookName(String bookName) {
		this.bookName = bookName;
	}
	public String getAuthor() {
		return author;
	}
	public void setAuthor(String author) {
		this.author = author;
	}
	public String getPublishTime() {
		return publishTime;
	}
	public void setPublishTime(String publishTime) {
		this.publishTime = publishTime;
	}
	public String getTheoryCategory() {
		return theoryCategory;
	}
	public void setTheoryCategory(String theoryCategory) {
		this.theoryCategory = theoryCategory;
	}
	public String getCoreTheoryAnalysis() {
		return coreTheoryAnalysis;
	}
	public void setCoreTheoryAnalysis(String coreTheoryAnalysis) {
		this.coreTheoryAnalysis = coreTheoryAnalysis;
	}
	public String getCoreTheorySummary() {
		return coreTheorySummary;
	}
	public void setCoreTheorySummary(String coreTheorySummary) {
		this.coreTheorySummary = coreTheorySummary;
	}
	public String getLayerInterpret() {
		return layerInterpret;
	}
	public void setLayerInterpret(String layerInterpret) {
		this.layerInterpret = layerInterpret;
	}
	public String getSourceApi() {
		return sourceApi;
	}
	public void setSourceApi(String sourceApi) {
		this.sourceApi = sourceApi;
	}
	public String getUniqueKey() {
		return uniqueKey;
	}
	public void setUniqueKey(String uniqueKey) {
		this.uniqueKey = uniqueKey;
	}
	public Integer getCollectStatus() {
		return collectStatus;
	}
	public void setCollectStatus(Integer collectStatus) {
		this.collectStatus = collectStatus;
	}
	public Integer getDelFlag() {
		return delFlag;
	}
	public void setDelFlag(Integer delFlag) {
		this.delFlag = delFlag;
	}
	public LocalDateTime getCreateTime() {
		return createTime;
	}
	public void setCreateTime(LocalDateTime createTime) {
		this.createTime = createTime;
	}
	public LocalDateTime getUpdateTime() {
		return updateTime;
	}
	public void setUpdateTime(LocalDateTime updateTime) {
		this.updateTime = updateTime;
	}
	public String getSourceAddress() {
		return sourceAddress;
	}
	public void setSourceAddress(String sourceAddress) {
		this.sourceAddress = sourceAddress;
	}

	
    
}