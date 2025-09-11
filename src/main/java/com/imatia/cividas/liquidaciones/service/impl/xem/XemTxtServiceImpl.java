package com.imatia.cividas.liquidaciones.service.impl.xem;

import com.imatia.cividas.liquidaciones.service.xem.XemTxtService;
import com.imatia.cividas.liquidaciones.model.xem.XemTxt;
import com.imatia.cividas.liquidaciones.repository.xem.XemTxtRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class XemTxtServiceImpl implements XemTxtService {

    private XemTxtRepository xemTxtRepository;

    @Autowired
    public XemTxtServiceImpl(XemTxtRepository xemTxtRepository) {
        this.xemTxtRepository = xemTxtRepository;
    }

    @Override
    public XemTxt create(XemTxt xemTxt) {
        return xemTxtRepository.save(xemTxt);
    }

}
