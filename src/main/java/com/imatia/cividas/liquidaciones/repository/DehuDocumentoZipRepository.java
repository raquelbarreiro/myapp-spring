package com.imatia.cividas.liquidaciones.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.imatia.cividas.liquidaciones.model.DehuDocumentoZip;

@Repository
public interface DehuDocumentoZipRepository extends CrudRepository<DehuDocumentoZip, String> {
}
