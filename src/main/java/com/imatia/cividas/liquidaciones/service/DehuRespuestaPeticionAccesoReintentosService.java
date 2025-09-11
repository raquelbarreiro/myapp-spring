package com.imatia.cividas.liquidaciones.service;

import java.util.List;
import java.util.Optional;

import com.imatia.cividas.liquidaciones.model.DehuRespuestaPeticionAccesoReintentos;

public interface DehuRespuestaPeticionAccesoReintentosService {
	
	List<DehuRespuestaPeticionAccesoReintentos> findAllTipoPeticionAcceso();
	
	List<DehuRespuestaPeticionAccesoReintentos> findAllTipoConsultaRealizadas();

	Optional<DehuRespuestaPeticionAccesoReintentos> findByIdentificador(String identificador);
	
	void save(DehuRespuestaPeticionAccesoReintentos dehuRespuestaPeticionAccesoReintentos);
	
	void updateNumReintentos(DehuRespuestaPeticionAccesoReintentos dehuRespuestaPeticionAccesoReintentos);
	
	void deleteByIdentificador(String identificador);

}
