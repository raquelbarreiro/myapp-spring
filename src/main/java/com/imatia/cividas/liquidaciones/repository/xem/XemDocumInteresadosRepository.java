package com.imatia.cividas.liquidaciones.repository.xem;

import com.imatia.cividas.liquidaciones.model.xem.XemDocumInteresados;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface XemDocumInteresadosRepository extends CrudRepository<XemDocumInteresados, Integer> {
}
