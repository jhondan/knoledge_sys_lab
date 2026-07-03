package com.knowledge.dto;


import lombok.Data;

@Data
public class FillDetailDTO {
    private String theory_category;
    private String core_theory_analysis;
    private String core_theory_summary;
    private String layer_interpret;
    private String source_address;
	public String getTheory_category() {
		return theory_category;
	}
	public void setTheory_category(String theory_category) {
		this.theory_category = theory_category;
	}
	public String getCore_theory_analysis() {
		return core_theory_analysis;
	}
	public void setCore_theory_analysis(String core_theory_analysis) {
		this.core_theory_analysis = core_theory_analysis;
	}
	public String getCore_theory_summary() {
		return core_theory_summary;
	}
	public void setCore_theory_summary(String core_theory_summary) {
		this.core_theory_summary = core_theory_summary;
	}
	public String getLayer_interpret() {
		return layer_interpret;
	}
	public void setLayer_interpret(String layer_interpret) {
		this.layer_interpret = layer_interpret;
	}
	public String getSource_address() {
		return source_address;
	}
	public void setSource_address(String source_address) {
		this.source_address = source_address;
	}
	
    
}
