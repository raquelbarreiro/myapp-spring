package com.imatia.cividas.liquidaciones.service.impl.xem;

import com.imatia.cividas.liquidaciones.service.xem.XemTramitService;
import com.imatia.cividas.liquidaciones.model.xem.XemTramit;
import com.imatia.cividas.liquidaciones.repository.xem.XemTramitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class XemTramitServiceImpl implements XemTramitService {

    private XemTramitRepository xemTramitRepository;

    @Autowired
    public XemTramitServiceImpl(XemTramitRepository xemTramitRepository) {
        this.xemTramitRepository = xemTramitRepository;
    }

    @Override
    public XemTramit create(XemTramit xemTramit) {
        return xemTramitRepository.save(xemTramit);
    }

	@Override
	public void setIdTxt(Long tramitId, Long idTxt) {
		
		xemTramitRepository.setIdTxt(tramitId, idTxt);
	}
}
