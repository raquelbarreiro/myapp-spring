package com.imatia.cividas.liquidaciones.mapper;

import java.math.BigInteger;
import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.stereotype.Component;

import com.imatia.cividas.liquidaciones.model.DehuRespuestaPeticionAcceso;
import com.imatia.cividas.registro.lema.common.response.ResponseDehuData;
import com.imatia.cividas.registro.lema.wsdl.consultarealizadas.RespuestaConsultaRealizadas;
import com.imatia.cividas.registro.lema.wsdl.respuestapeticionacceso.RespuestaPeticionAcceso;

@Component
public class DehuRespuestaPeticionAccesoMapper {

	public static void mapToSimpleDehuRespuestaPeticionAcceso(DehuRespuestaPeticionAcceso dehuRespuestaPeticionAcceso,
			ResponseDehuData<? extends Object> responseDehuData) {
		dehuRespuestaPeticionAcceso.setId(UUID.randomUUID().toString());
		dehuRespuestaPeticionAcceso.setCode(Integer.parseInt(responseDehuData.getCommonServiceData().getCode()));
		dehuRespuestaPeticionAcceso.setCodeDescription(responseDehuData.getCommonServiceData().getDescription());

		if (responseDehuData.getSpecificStateData() instanceof RespuestaConsultaRealizadas) {

			RespuestaConsultaRealizadas consultaRealizadas = (RespuestaConsultaRealizadas) responseDehuData
					.getSpecificStateData();
			dehuRespuestaPeticionAcceso.setIdentificador(consultaRealizadas.getIdentificador());
			dehuRespuestaPeticionAcceso.setCodigoOrigen(new BigInteger(consultaRealizadas.getCodigoOrigen()));
			dehuRespuestaPeticionAcceso.setFechaEvento(LocalDateTime.now());
		} else {

			RespuestaPeticionAcceso respuestaPeticionAcceso = (RespuestaPeticionAcceso) responseDehuData
					.getSpecificStateData();
			dehuRespuestaPeticionAcceso.setIdentificador(respuestaPeticionAcceso.getIdentificador());
			dehuRespuestaPeticionAcceso.setCodigoOrigen(respuestaPeticionAcceso.getCodigoOrigen());
			dehuRespuestaPeticionAcceso.setFechaEvento(LocalDateTime.now());
		}

	}

	public static void mapToErrorDehuRespuestaPeticionAcceso(DehuRespuestaPeticionAcceso dehuRespuestaPeticionAcceso,
			ResponseDehuData<? extends Object> peticionAcceso) {
		dehuRespuestaPeticionAcceso.setId(UUID.randomUUID().toString());

		dehuRespuestaPeticionAcceso.setCode(Integer.parseInt(peticionAcceso.getCommonServiceData().getCode()));
		dehuRespuestaPeticionAcceso.setCodeDescription(peticionAcceso.getCommonServiceData().getDescription());

	}

}
