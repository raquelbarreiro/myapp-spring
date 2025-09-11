package com.imatia.cividas.liquidaciones.repository.xem;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.imatia.cividas.liquidaciones.model.xem.XemTramit;

@Repository
public interface XemTramitRepository extends CrudRepository<XemTramit, Long> {

	@Modifying
	@Query("update XemTramit t set t.idTxt = :idTxt where t.id = :tramitId")
	void setIdTxt(@Param(value = "tramitId") Long tramitId, @Param(value = "idTxt") Long idTxt);
}
