package com.imatia.cividas.liquidaciones.repository;

import java.util.List;
import java.util.Optional;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.imatia.cividas.liquidaciones.model.DehuRespuestaPeticionAccesoReintentos;

@Repository
public interface DehuRespuestaPeticionAccesoReintentosRepository extends CrudRepository<DehuRespuestaPeticionAccesoReintentos, String> {
	
	List<DehuRespuestaPeticionAccesoReintentos> findAllByTipo(String tipo);

	Optional<DehuRespuestaPeticionAccesoReintentos> findByIdentificador(String identificador);
	
    @Modifying
    @Transactional
    @Query("UPDATE DehuRespuestaPeticionAccesoReintentos d SET d.numReintentos = :num WHERE d.identificador = :id ")
    void updateNumReintentosByIdentificador(@Param("id") String identificador, @Param("num") Integer numReintentos);    
    
    void deleteByIdentificador(String identificador);    

}
