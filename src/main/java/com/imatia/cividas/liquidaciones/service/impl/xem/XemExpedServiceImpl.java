package com.imatia.cividas.liquidaciones.service.impl.xem;

import com.imatia.cividas.liquidaciones.service.xem.XemExpedService;
import com.imatia.cividas.liquidaciones.model.xem.XemExped;
import com.imatia.cividas.liquidaciones.repository.xem.XemExpedRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class XemExpedServiceImpl implements XemExpedService {

    private XemExpedRepository xemExpedRepository;

    @Autowired
    public XemExpedServiceImpl(XemExpedRepository xemExpedRepository) {
        this.xemExpedRepository = xemExpedRepository;
    }

    @Override
    public XemExped create(XemExped xemExped) {
        return xemExpedRepository.save(xemExped);
    }
}
