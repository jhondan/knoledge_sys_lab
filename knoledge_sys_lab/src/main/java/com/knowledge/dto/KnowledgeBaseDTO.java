package com.knowledge.dto;


import lombok.Data;
import java.time.LocalDateTime;

@Data
public class KnowledgeBaseDTO {
    private Long id;
    private Integer subjectId;
    private String subjectName;
    private String bookName;
    private String author;
    private String publishTime;
    private String theoryCategory;
    private String coreTheoryAnalysis;
    private String coreTheorySummary;
    private String layerInterpret;
    private Integer collectStatus;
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
	public String getSubjectName() {
		return subjectName;
	}
	public void setSubjectName(String subjectName) {
		this.subjectName = subjectName;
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
	public Integer getCollectStatus() {
		return collectStatus;
	}
	public void setCollectStatus(Integer collectStatus) {
		this.collectStatus = collectStatus;
	}
	public String getSourceAddress() {
		return sourceAddress;
	}
	public void setSourceAddress(String sourceAddress) {
		this.sourceAddress = sourceAddress;
	}


    
    
}
