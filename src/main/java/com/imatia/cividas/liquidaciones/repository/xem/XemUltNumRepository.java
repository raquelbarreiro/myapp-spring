package com.imatia.cividas.liquidaciones.repository.xem;

import com.imatia.cividas.liquidaciones.model.xem.XemUltNum;

import javax.persistence.LockModeType;

import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

public interface XemUltNumRepository extends CrudRepository<XemUltNum, Integer> {

	@Lock(LockModeType.PESSIMISTIC_WRITE)
    XemUltNum findXemUltNumByUnr(Integer unr);
	
	@Query(value = "update ult_num set nexp = (case when SUBSTRING(nexp FROM 1 FOR 2) == SUBSTRING(year(today) from 3 for 2) then nexp + 1 else SUBSTRING(year(today) from 3 for 2) * 10000000 end) where unr = 9999", nativeQuery = true)
	@Modifying
	void increaseXemUltNum();
	
	
}
