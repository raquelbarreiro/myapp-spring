package com.imatia.cividas.liquidaciones.service.impl.xem;

import com.imatia.cividas.liquidaciones.service.xem.XemAhoraEnService;
import com.imatia.cividas.liquidaciones.model.xem.XemAhoraEn;
import com.imatia.cividas.liquidaciones.repository.xem.XemAhoraEnRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class XemAhoraEnServiceImpl implements XemAhoraEnService {

    private XemAhoraEnRepository xemAhoraEnRepository;

    @Autowired
    public XemAhoraEnServiceImpl(XemAhoraEnRepository xemAhoraEnRepository) {
        this.xemAhoraEnRepository = xemAhoraEnRepository;
    }

    @Override
    public XemAhoraEn create(XemAhoraEn xemAhoraEn) {
        return xemAhoraEnRepository.save(xemAhoraEn);
    }
}
