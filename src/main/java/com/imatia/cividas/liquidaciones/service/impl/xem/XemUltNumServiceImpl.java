package com.imatia.cividas.liquidaciones.service.impl.xem;

import com.imatia.cividas.liquidaciones.service.xem.XemUltNumService;
import com.imatia.cividas.liquidaciones.model.xem.XemUltNum;
import com.imatia.cividas.liquidaciones.repository.xem.XemUltNumRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class XemUltNumServiceImpl implements XemUltNumService {

    private XemUltNumRepository xenUltNumRepository;

    @Autowired
    public XemUltNumServiceImpl(XemUltNumRepository xenUltNumRepository) {
        this.xenUltNumRepository = xenUltNumRepository;
    }

    @Override
    public XemUltNum updateByUnr(XemUltNum ultNum) {
        return xenUltNumRepository.save(ultNum);
    }
}
