package com.imatia.cividas.registro.lema.common.response;

public class CommonServiceData {

	private String code;
	private String description;

	public CommonServiceData() {
		this.code = "200";
		this.description = "OK";
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

}
