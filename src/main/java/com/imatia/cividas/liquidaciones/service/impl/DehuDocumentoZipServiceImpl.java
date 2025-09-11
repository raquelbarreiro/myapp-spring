package com.imatia.cividas.liquidaciones.service.impl;

import com.imatia.cividas.liquidaciones.service.DehuDocumentoZipService;
import com.imatia.cividas.liquidaciones.model.DehuDocumentoZip;
import com.imatia.cividas.liquidaciones.repository.DehuDocumentoZipRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DehuDocumentoZipServiceImpl implements DehuDocumentoZipService {

    private DehuDocumentoZipRepository dehuDocumentoZipRepository;

    @Autowired
    public DehuDocumentoZipServiceImpl(DehuDocumentoZipRepository dehuDocumentoZipRepository) {
        this.dehuDocumentoZipRepository = dehuDocumentoZipRepository;
    }

    @Override
    public void create(DehuDocumentoZip dehuDocumentoZip) {
            dehuDocumentoZipRepository.save(dehuDocumentoZip);
    }
}
