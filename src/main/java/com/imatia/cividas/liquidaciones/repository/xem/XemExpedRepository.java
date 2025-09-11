package com.imatia.cividas.liquidaciones.repository.xem;

import com.imatia.cividas.liquidaciones.model.xem.XemExped;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface XemExpedRepository extends CrudRepository<XemExped, Integer> {
}
