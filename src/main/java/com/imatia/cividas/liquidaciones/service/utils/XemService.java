package com.imatia.cividas.liquidaciones.service.utils;

import com.imatia.cividas.liquidaciones.model.NotificationExtraData;
import com.imatia.cividas.liquidaciones.model.xem.*;
import com.imatia.cividas.liquidaciones.service.liquidaciones.DehuCronService;
import com.imatia.cividas.liquidaciones.service.xem.*;
import com.imatia.cividas.liquidaciones.model.DehuRespuestaPeticionAcceso;
import com.imatia.cividas.liquidaciones.model.sujetos.RespuestaBuscarSujetos;
import com.imatia.cividas.registro.common.model.response.RegAsientoResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class XemService {

    private static final Logger LOGGER = LoggerFactory.getLogger(XemService.class);

    private final PropertiesUtils propertiesUtil;
    private final XemDocumService xemDocumService;
    private final XemDocumInteresadosService xemDocumInteresadosService;
    private final XemExpedService xemExpedService;
    private final XemAhoraEnService xemAhoraEnService;
    private final XemTramitService xemTramitService;
    private final XemTxtService xemTxtService;

    public XemService(PropertiesUtils propertiesUtil, XemDocumService xemDocumService, XemDocumInteresadosService xemDocumInteresadosService, XemExpedService xemExpedService, XemAhoraEnService xemAhoraEnService, XemTramitService xemTramitService, XemTxtService xemTxtService) {
        this.propertiesUtil = propertiesUtil;
        this.xemDocumService = xemDocumService;
        this.xemDocumInteresadosService = xemDocumInteresadosService;
        this.xemExpedService = xemExpedService;
        this.xemAhoraEnService = xemAhoraEnService;
        this.xemTramitService = xemTramitService;
        this.xemTxtService = xemTxtService;
    }

    public XemDocum manageXem(DehuRespuestaPeticionAcceso dehuRespuestaPeticionAcceso, RespuestaBuscarSujetos respuestaBuscarSujetos, NotificationExtraData notificationExtraData) {
        XemDocum xemDocum = xemDocumService.create(dehuRespuestaPeticionAcceso, respuestaBuscarSujetos, notificationExtraData);

        XemDocumInteresados xemDocumInteresados = new XemDocumInteresados();
        xemDocumInteresados.setDocum(xemDocum.getDocum());
        xemDocumInteresados.setIdSujeto(respuestaBuscarSujetos.getIdSujeto());
        xemDocumInteresadosService.create(xemDocumInteresados);

        XemExped xemExped = new XemExped();
        xemExped.setNexp(xemDocum.getDocum());
        xemExped.setFecexp(notificationExtraData.getCurrentDate());
        xemExped.setDesde(notificationExtraData.getCurrentDate());
        xemExped.setAhoraEn(propertiesUtil.getProperty("xem.servicioDestino"));
        xemExpedService.create(xemExped);

        XemAhoraEn xemAhoraEn = new XemAhoraEn();
        xemAhoraEn.setAlias(propertiesUtil.getProperty("xem.servicioDestino"));
        xemAhoraEn.setNexp(xemDocum.getDocum());
        xemAhoraEn.setEnviado(notificationExtraData.getCurrentDate());
        xemAhoraEnService.create(xemAhoraEn);

        createFirstXemTramit(notificationExtraData);
        createSecondXemTramit(dehuRespuestaPeticionAcceso.getTipoDeEnvio(), notificationExtraData);
        createThirdXemTramit(notificationExtraData);

        return xemDocum;
    }

    public void updateXemNumReg(XemDocum xemDocum, RegAsientoResponse asientoResponse) {
        xemDocum.setNumreg(asientoResponse.getNuRgEntrada());
        xemDocumService.update(xemDocum);
    }

    private void createXemTramit(int numTram, String tipo, String subtipo, NotificationExtraData notificationExtraData) {
        XemTramit xemTramit = new XemTramit();
        xemTramit.setNexp(notificationExtraData.getCurrentDocum());
        xemTramit.setUnr((short) 0);
        xemTramit.setNumtram(numTram);
        xemTramit.setFectram(notificationExtraData.getCurrentDate());
        xemTramit.setSeract(propertiesUtil.getProperty("xem.usuario"));
        xemTramit.setServicio(propertiesUtil.getProperty("xem.servicioDestino"));
        xemTramit.setTipo(tipo);
        xemTramit.setIdTxt(null);
        xemTramit.setSubtipo(subtipo);
        xemTramit.setHora(notificationExtraData.getCurrentDate());
        xemTramitService.create(xemTramit);
    }

    public XemTramit createXemTramitByFile(int numTram, String fileName, String tipo, NotificationExtraData notificationExtraData) {
        XemTramit xemTramit = new XemTramit();
        xemTramit.setNexp(notificationExtraData.getCurrentDocum());
        xemTramit.setUnr((short) 0);
        xemTramit.setNumtram(numTram);
        xemTramit.setFectram(notificationExtraData.getCurrentDate());
        xemTramit.setSeract(propertiesUtil.getProperty("xem.usuario"));
        xemTramit.setServicio(propertiesUtil.getProperty("xem.servicioDestino"));
        xemTramit.setTipo(Optional.ofNullable(tipo).orElse("ADS"));
        xemTramit.setSubtipo(fileName);
        xemTramit.setHora(notificationExtraData.getCurrentDate());
        return xemTramitService.create(xemTramit);
    }

    public void createXemTramitByRegister(NotificationExtraData notificationExtraData) {
        XemTramit xemTramit = new XemTramit();
        xemTramit.setNexp(notificationExtraData.getCurrentDocum());
        xemTramit.setUnr((short) 0);
        xemTramit.setNumtram(notificationExtraData.getCurrentTramitNumber());
        xemTramit.setFectram(notificationExtraData.getCurrentDate());
        xemTramit.setSeract(propertiesUtil.getProperty("xem.servicioDestino"));
        xemTramit.setServicio(propertiesUtil.getProperty("xem.servicioDestino"));
        xemTramit.setTipo("---");
        xemTramit.setSubtipo("Ahora en");
        xemTramit.setHora(notificationExtraData.getCurrentDate());
        xemTramitService.create(xemTramit);
    }

    private void createFirstXemTramit(NotificationExtraData notificationExtraData) {
        createXemTramit(1, "RXE", propertiesUtil.getProperty("xem.usuario"), notificationExtraData);
    }

    private void createSecondXemTramit(String tipoDeEnvio, NotificationExtraData notificationExtraData) {
        createXemTramit(2, propertiesUtil.getProperty("xem.tramiteDehu"), tipoDeEnvio, notificationExtraData);
    }

    private void createThirdXemTramit(NotificationExtraData notificationExtraData) {
        createXemTramit(3, "TCR", propertiesUtil.getProperty("xem.servicioDestino"), notificationExtraData);
    }

    public void createXemTramitAndXemTxtByFile(String fileName, String alfrescoId, NotificationExtraData notificationExtraData) {
    	XemTramit xemTramit = createXemTramitByFile(notificationExtraData.getCurrentTramitNumber(), fileName, null, notificationExtraData);
    	XemTxt xemTxt = createXemTxt(alfrescoId, notificationExtraData, null);
    	xemTramitService.setIdTxt(xemTramit.getId(), xemTxt.getIdTxt());
    }

    public void createXemTramitAndXemTxtByFile(String fileName, String alfrescoId, NotificationExtraData notificationExtraData, String tipo, String signedId) {
        
    	XemTramit xemTramit = createXemTramitByFile(notificationExtraData.getCurrentTramitNumber(), fileName, tipo, notificationExtraData);
        XemTxt xemTxt = createXemTxt(alfrescoId, notificationExtraData, signedId);
        xemTramitService.setIdTxt(xemTramit.getId(), xemTxt.getIdTxt());
    }

    private XemTxt createXemTxt(String alfrescoDocumentId, NotificationExtraData notificationExtraData, String signedId) {
        XemTxt xemTxt = new XemTxt();
        xemTxt.setNexp(notificationExtraData.getCurrentDocum());
        xemTxt.setUnr(0);
        xemTxt.setTram(notificationExtraData.getCurrentTramitNumber());
        xemTxt.setFirma(propertiesUtil.getProperty("xem.usuario"));
        xemTxt.setFecha(notificationExtraData.getCurrentDate());
        xemTxt.setIdDoc(alfrescoDocumentId);
        if (signedId != null)
            xemTxt.setIdDocFirmado(signedId.split(";")[0]);
        LOGGER.info("Create XemTxt. Nexp='"+xemTxt.getNexp()+"', Unr='"+xemTxt.getUnr()+"', Tram='"+xemTxt.getTram()+"', Firma='"+xemTxt.getFirma()+"', "
        		+ "Fecha='"+xemTxt.getFecha()+"', IdDoc='"+xemTxt.getIdDoc()+"', IdDocfirmado='"+xemTxt.getIdDocFirmado()+"'.");        
        return xemTxtService.create(xemTxt);
    }


}
