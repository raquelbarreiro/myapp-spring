package com.imatia.cividas.liquidaciones.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.imatia.cividas.liquidaciones.model.DehuDetalleDocumento;

@Repository
public interface DehuDetalleDocumentoRepository extends CrudRepository<DehuDetalleDocumento, String> {
}

