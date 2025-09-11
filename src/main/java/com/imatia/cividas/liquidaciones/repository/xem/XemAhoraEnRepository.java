package com.imatia.cividas.liquidaciones.repository.xem;

import com.imatia.cividas.liquidaciones.model.xem.XemAhoraEn;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface XemAhoraEnRepository extends CrudRepository<XemAhoraEn, Integer> {
}
