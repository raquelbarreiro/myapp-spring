package com.imatia.cividas.liquidaciones.service.impl.xem;

import com.imatia.cividas.liquidaciones.service.xem.XemDocumInteresadosService;
import com.imatia.cividas.liquidaciones.model.xem.XemDocumInteresados;
import com.imatia.cividas.liquidaciones.repository.xem.XemDocumInteresadosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class XemDocumInteresadosServiceImpl implements XemDocumInteresadosService {

    private XemDocumInteresadosRepository xemDocumInteresadosRepository;

    @Autowired
    public XemDocumInteresadosServiceImpl(XemDocumInteresadosRepository xemDocumInteresadosRepository) {
        this.xemDocumInteresadosRepository = xemDocumInteresadosRepository;
    }

    @Override
    public XemDocumInteresados create(XemDocumInteresados xemDocumInteresados) {
        return xemDocumInteresadosRepository.save(xemDocumInteresados);
    }
}
