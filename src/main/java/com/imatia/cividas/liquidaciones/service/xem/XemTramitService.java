package com.imatia.cividas.liquidaciones.service.xem;

import com.imatia.cividas.liquidaciones.model.xem.XemTramit;

public interface XemTramitService {

    XemTramit create(XemTramit xemTramit);
    
    void setIdTxt(Long tramitId, Long idTxt);

}
