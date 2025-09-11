package com.imatia.cividas.liquidaciones.service.impl.xem;

import com.imatia.cividas.liquidaciones.service.xem.XemDocumService;
import com.imatia.cividas.liquidaciones.model.DehuRespuestaPeticionAcceso;
import com.imatia.cividas.liquidaciones.model.sujetos.RespuestaBuscarSujetos;
import com.imatia.cividas.liquidaciones.model.xem.XemDocum;
import com.imatia.cividas.liquidaciones.repository.xem.XemDocumRepository;
import com.imatia.cividas.liquidaciones.service.utils.PropertiesUtils;
import com.imatia.cividas.liquidaciones.model.NotificationExtraData;

import org.apache.commons.lang3.math.NumberUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.Optional;

@Service
public class XemDocumServiceImpl implements XemDocumService {

    private XemDocumRepository xemDocumRepository;
    private PropertiesUtils propertiesUtil;

    @Autowired
    public XemDocumServiceImpl(XemDocumRepository xemDocumRepository, PropertiesUtils propertiesUtil) {
        this.xemDocumRepository = xemDocumRepository;
        this.propertiesUtil = propertiesUtil;
    }

    @Override
    public XemDocum create(DehuRespuestaPeticionAcceso peticionAcceso, RespuestaBuscarSujetos respuestaBuscarSujetos, NotificationExtraData notificationExtraData) {
        XemDocum xemDocum = new XemDocum();
        Integer documValue = notificationExtraData.getCurrentDocum();

        xemDocum.setNexp(documValue);
        xemDocum.setDocum(documValue);

        xemDocum.setDni(Optional.ofNullable(peticionAcceso.getNifOrganismoEmisor()).orElse(peticionAcceso.getCodigoOrganismoEmisor()));
        xemDocum.setApeInter(peticionAcceso.getNombreOrganismoEmisor());

        xemDocum.setDomicilio(respuestaBuscarSujetos.getDecCalle()== null ? "DESCONOCIDO" :
                respuestaBuscarSujetos.getDecCalle().trim()  + ", " + respuestaBuscarSujetos.getNumCasa());
        
        xemDocum.setNum((short)NumberUtils.toInt(respuestaBuscarSujetos.getNumCasa(), 1));
        xemDocum.setLocalidad(respuestaBuscarSujetos.getDecMuni() == null ? "DESCONOCIDA" :
            respuestaBuscarSujetos.getDecMuni().trim());
        xemDocum.setCodPostal(Integer.valueOf(respuestaBuscarSujetos.getCodPost()));

        xemDocum.setFecgrab(notificationExtraData.getCurrentDate());
        xemDocum.setFecreg(notificationExtraData.getCurrentDate());

        SimpleDateFormat formatoHora = new SimpleDateFormat("HH:mm");
        xemDocum.setHorgrab(formatoHora.format(notificationExtraData.getCurrentDate()));

        xemDocum.setDecretoServicio(Short.valueOf(propertiesUtil.getProperty("xem.servicioDestino")));
        xemDocum.setDecretoUsuario(propertiesUtil.getProperty("xem.usuario"));
        xemDocum.setAsunto(peticionAcceso.getConcepto());
        xemDocum.setAsuntoExtend(peticionAcceso.getDescripcion());

        return xemDocumRepository.save(xemDocum);
    }

    @Override
    public XemDocum update(XemDocum xemDocum) {
        return xemDocumRepository.save(xemDocum);
    }

}
