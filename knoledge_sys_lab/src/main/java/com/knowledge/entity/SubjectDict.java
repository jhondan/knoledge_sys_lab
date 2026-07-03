package com.knowledge.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.knowledge.dto.KnowledgeBaseTreeDTO;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;


@Data
@TableName("subject_dict")
public class SubjectDict {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private String subjectName;
    private Integer sortNo;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    // 存储当前分类下知识库列表（树形子节点）
    @TableField(exist = false)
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
	public List<KnowledgeBaseTreeDTO> getChildren() {
		return children;
	}
	public void setChildren(List<KnowledgeBaseTreeDTO> children) {
		this.children = children;
	}
    
    
}

    
    
