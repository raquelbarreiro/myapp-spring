package com.imatia.cividas.liquidaciones.repository.xem;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.imatia.cividas.liquidaciones.model.xem.XemTxt;

@Repository
public interface XemTxtRepository extends CrudRepository<XemTxt, Long> {

}
