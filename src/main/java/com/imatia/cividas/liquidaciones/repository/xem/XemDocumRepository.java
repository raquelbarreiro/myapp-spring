package com.imatia.cividas.liquidaciones.repository.xem;

import com.imatia.cividas.liquidaciones.model.xem.XemDocum;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.jpa.repository.Query;

public interface XemDocumRepository extends CrudRepository<XemDocum, Integer> {

    @Query("SELECT MAX(x.nexp) FROM XemDocum x")
    Integer findMaxNexp();

}
