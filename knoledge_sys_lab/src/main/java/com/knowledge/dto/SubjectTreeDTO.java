package com.knowledge.dto;


import lombok.Data;
import java.util.List;

@Data
public class SubjectTreeDTO {
    private Integer id;
    private String subjectName;
    private Integer sortNo;
    private List<KnowledgeBaseTreeDTO> children;
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getSubjectName() {
		return subjectName;
	}
	public void setSubjectName(String subjectName) {
		this.subjectName = subjectName;
	}
	public Integer getSortNo() {
		return sortNo;
	}
	public void setSortNo(Integer sortNo) {
		this.sortNo = sortNo;
	}
	public List<KnowledgeBaseTreeDTO> getChildren() {
		return children;
	}
	public void setChildren(List<KnowledgeBaseTreeDTO> children) {
		this.children = children;
	}
    
    
}
