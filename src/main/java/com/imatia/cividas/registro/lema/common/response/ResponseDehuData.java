package com.imatia.cividas.registro.lema.common.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

public class ResponseDehuData<R> {

	CommonServiceData commonServiceData = new CommonServiceData();;
	
	@JsonInclude(Include.NON_NULL)
	R specificStateData;
	
	public ResponseDehuData() {
		this.commonServiceData = new CommonServiceData();
	}

	public R getSpecificStateData() {
		return specificStateData;
	}

	public void setSpecificStateData(R specificStateData) {
		this.specificStateData = specificStateData;
	}

	public CommonServiceData getCommonServiceData () {
		return commonServiceData;
	}

	public void setCommonServiceData(CommonServiceData commonServiceData) {
		this.commonServiceData = commonServiceData;
	}
}