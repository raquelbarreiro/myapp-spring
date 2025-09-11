package com.imatia.cividas.liquidaciones.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.imatia.cividas.liquidaciones.model.DehuRespuestaPeticionAcceso;

@Repository
public interface DehuRespuestaPeticionAccesoRepository extends CrudRepository<DehuRespuestaPeticionAcceso, String> {

	boolean existsByIdentificadorAndCode(String identificador, int code);
	
	Optional<DehuRespuestaPeticionAcceso> findFirstByIdentificadorAndTipoOrderByFechaEventoDesc(String identificador, String tipo);
	
	@Modifying
	@Query("UPDATE DehuRespuestaPeticionAcceso d SET d.numDocXem = :numDocXem WHERE d.id = :id")
	int updateNumDocXemByIdentificador(@Param("id") String id, @Param("numDocXem") Integer numDocXem);

}
