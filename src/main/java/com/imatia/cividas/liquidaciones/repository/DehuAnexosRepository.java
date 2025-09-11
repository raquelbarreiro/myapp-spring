package com.imatia.cividas.liquidaciones.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.imatia.cividas.liquidaciones.model.DehuAnexos;

@Repository
public interface DehuAnexosRepository extends CrudRepository<DehuAnexos, String> {
}

