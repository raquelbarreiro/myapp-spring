package com.imatia.cividas.liquidaciones.repository;

import java.time.LocalDateTime;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.imatia.cividas.liquidaciones.model.DehuUltimaEjecucion;

@Repository
public interface DehuUltimaEjecucionRepository extends CrudRepository<DehuUltimaEjecucion, LocalDateTime> {

	@Modifying
	@Query("update DehuUltimaEjecucion due set due.ultimaEjecucion = :newDateTime")
	@Transactional
	void setUltimaEjecucion(@Param(value = "newDateTime") LocalDateTime newDateTime);

}
