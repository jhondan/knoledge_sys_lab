package com.knowledge.dto;


import lombok.Data;

@Data
public class KnowledgeBaseTreeDTO {
    private Long id;
    private String bookName;
    private String author;
    private Integer collectStatus;
    private String theoryCategory;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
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
	public Integer getCollectStatus() {
		return collectStatus;
	}
	public void setCollectStatus(Integer collectStatus) {
		this.collectStatus = collectStatus;
	}
	public String getTheoryCategory() {
		return theoryCategory;
	}
	public void setTheoryCategory(String theoryCategory) {
		this.theoryCategory = theoryCategory;
	}
    
    
}