package com.imatia.cividas.liquidaciones.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.imatia.cividas.liquidaciones.model.DehuRespuestaLocaliza;

@Repository
public interface DehuRespuestaLocalizaRepository extends CrudRepository<DehuRespuestaLocaliza, String> {
}


