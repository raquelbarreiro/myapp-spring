package com.imatia.cividas.registro.lema.interfaces;

import com.imatia.cividas.registro.lema.common.response.ResponseDehuData;
import com.imatia.cividas.registro.lema.wsdl.consultaacusepdf.ConsultaAcusePdf;
import com.imatia.cividas.registro.lema.wsdl.consultaanexos.ConsultaAnexos;
import com.imatia.cividas.registro.lema.wsdl.localiza.Localiza;
import com.imatia.cividas.registro.lema.wsdl.peticionacceso.PeticionAcceso;
import com.imatia.cividas.registro.lema.wsdl.respuestaconsultaacusepdf.RespuestaConsultaAcusePdf;
import com.imatia.cividas.registro.lema.wsdl.respuestaconsultaanexos.RespuestaConsultaAnexos;
import com.imatia.cividas.registro.lema.wsdl.respuestalocaliza.RespuestaLocaliza;
import com.imatia.cividas.registro.lema.wsdl.respuestapeticionacceso.RespuestaPeticionAcceso;

import feign.Headers;
import feign.RequestLine;


public interface IDehu {

	@RequestLine("POST /dehu/localiza")
	@Headers("Content-Type: application/json")
	ResponseDehuData<RespuestaLocaliza> localiza(Localiza queryData);

	@RequestLine("POST /dehu/peticionAcceso")
	@Headers("Content-Type: application/json")
	ResponseDehuData<RespuestaPeticionAcceso> peticionAcceso(PeticionAcceso peticionAcceso);

	@RequestLine("POST /dehu/consultaAnexos")
	@Headers("Content-Type: application/json")
	ResponseDehuData<RespuestaConsultaAnexos> consultaAnexos(ConsultaAnexos consultaAnexos);
	
	@RequestLine("POST /dehu/consultaAcusePdf")
	@Headers("Content-Type: application/json")
	ResponseDehuData<RespuestaConsultaAcusePdf> consultaAcusePdf(ConsultaAcusePdf consultaAcusePdf);
}