package com.imatia.cividas.liquidaciones.service.impl;

import com.imatia.cividas.liquidaciones.service.CmisService;
import com.imatia.cividas.liquidaciones.determiner.MimeTypeDeterminer;
import com.imatia.cividas.liquidaciones.model.DehuAnexos;
import com.imatia.cividas.liquidaciones.model.DehuRespuestaPeticionAcceso;
import com.imatia.cividas.liquidaciones.repository.DehuAnexosRepository;
import com.imatia.cividas.liquidaciones.service.DehuAnexosService;
import com.imatia.cividas.liquidaciones.service.utils.FileService;
import com.imatia.cividas.liquidaciones.model.NotificationExtraData;
import com.imatia.cividas.liquidaciones.service.utils.XemService;
import com.imatia.cividas.registro.lema.common.response.ResponseDehuData;
import com.imatia.cividas.registro.lema.wsdl.consultarealizadas.RespuestaConsultaRealizadas;
import com.imatia.cividas.registro.lema.wsdl.respuestaconsultaanexos.RespuestaConsultaAnexos;
import com.imatia.cividas.registro.lema.wsdl.respuestapeticionacceso.AnexoUrl;
import com.imatia.cividas.registro.lema.wsdl.respuestapeticionacceso.RespuestaPeticionAcceso;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.UUID;

@Service
public class DehuAnexosServiceImpl implements DehuAnexosService {

    private static final org.slf4j.Logger LOGGER = LoggerFactory.getLogger(DehuAnexosService.class);
    private DehuAnexosRepository repository;
    private final CmisService cmisService;
    private final FileService fileService;
    private final XemService xemService;

    @Autowired
    public DehuAnexosServiceImpl(DehuAnexosRepository repository, CmisService cmisService, FileService fileService, XemService xemService) {
        this.repository = repository;
        this.cmisService = cmisService;
        this.fileService = fileService;
        this.xemService = xemService;
    }

    @Override
    public void create(ResponseDehuData<RespuestaConsultaAnexos> response, RespuestaPeticionAcceso respuestaPeticionAcceso, DehuRespuestaPeticionAcceso dehuRespuestaPeticionAcceso, NotificationExtraData notificationExtraData) {
        DehuAnexos dehuAnexos = new DehuAnexos();
        dehuAnexos.setId(UUID.randomUUID().toString());
        dehuAnexos.setCode(Integer.parseInt(response.getCommonServiceData().getCode()));
        dehuAnexos.setDescripcionCodigo(response.getCommonServiceData().getCode());
        dehuAnexos.setMimeType(MimeTypeDeterminer.determineMimeTypeByExtension(response.getSpecificStateData().getDocumento().getMimeType()));
        dehuAnexos.setMetadatos(response.getSpecificStateData().getDocumento().getMetadatos());
        dehuAnexos.setDehuRespuestaPeticionAccesoId(dehuRespuestaPeticionAcceso);

        Set<DehuAnexos> dehuAnexosSet = dehuRespuestaPeticionAcceso.getAnexos();
        dehuAnexosSet.add(dehuAnexos);
        dehuRespuestaPeticionAcceso.setAnexos(dehuAnexosSet);

        String documentName = "anexo_" + dehuAnexosSet.size() + "_" + respuestaPeticionAcceso.getIdentificador() + "." + MimeTypeDeterminer.getExtension(response.getSpecificStateData().getDocumento().getMimeType());
        String alfrescoId = manageDocument(response.getSpecificStateData(), documentName);
        notificationExtraData.getIdsAlfresco().add(alfrescoId);
        dehuAnexos.setIdAlfresco(alfrescoId);

        xemService.createXemTramitAndXemTxtByFile(documentName, alfrescoId, notificationExtraData);
        notificationExtraData.incrementCurrentTramitNumber();

        repository.save(dehuAnexos);
    }

    @Override
    public void createAnexoWithUrl(AnexoUrl anexo, RespuestaPeticionAcceso respuestaPeticionAcceso, DehuRespuestaPeticionAcceso dehuRespuestaPeticionAcceso, NotificationExtraData notificationExtraData) {
        try {
            DehuAnexos dehuAnexos = new DehuAnexos();
            fileService.downloadAnexoFileByUrl(anexo.getEnlaceDocumento(), dehuAnexos);

            dehuAnexos.setId(UUID.randomUUID().toString());
            dehuAnexos.setDehuRespuestaPeticionAccesoId(dehuRespuestaPeticionAcceso);

            Set<DehuAnexos> dehuAnexosSet = dehuRespuestaPeticionAcceso.getAnexos();
            dehuAnexosSet.add(dehuAnexos);
            dehuRespuestaPeticionAcceso.setAnexos(dehuAnexosSet);

            // En el caso de las anexos_url, las extensión está 'hardcodeada' a PDF
            String documentName = "anexo_" + dehuAnexosSet.size() + "_" + respuestaPeticionAcceso.getIdentificador() + ".pdf";
            String alfrescoId = cmisService.createFile(documentName, dehuAnexos.getContenido());
            notificationExtraData.getIdsAlfresco().add(alfrescoId);
            dehuAnexos.setIdAlfresco(alfrescoId);

            xemService.createXemTramitAndXemTxtByFile(documentName, alfrescoId, notificationExtraData);
            notificationExtraData.incrementCurrentTramitNumber();

            repository.save(dehuAnexos);
        } catch (Exception e) {
            LOGGER.error("Error al obtener el anexo vía URL: " + anexo.getEnlaceDocumento(), e);
        }

    }

    @Override
    public void createAnexoWithUrl(com.imatia.cividas.registro.lema.wsdl.consultarealizadas.AnexoUrl anexo,
			RespuestaConsultaRealizadas respuestaConsultaRealizadas,
			DehuRespuestaPeticionAcceso dehuRespuestaPeticionAcceso, NotificationExtraData notificationExtraData) {

    	try {
            DehuAnexos dehuAnexos = new DehuAnexos();
            fileService.downloadAnexoFileByUrl(anexo.getEnlaceDocumento(), dehuAnexos);

            dehuAnexos.setId(UUID.randomUUID().toString());
            dehuAnexos.setDehuRespuestaPeticionAccesoId(dehuRespuestaPeticionAcceso);

            Set<DehuAnexos> dehuAnexosSet = dehuRespuestaPeticionAcceso.getAnexos();
            dehuAnexosSet.add(dehuAnexos);
            dehuRespuestaPeticionAcceso.setAnexos(dehuAnexosSet);

            // En el caso de las anexos_url, las extensión está 'hardcodeada' a PDF
            String documentName = "anexo_" + dehuAnexosSet.size() + "_" + respuestaConsultaRealizadas.getIdentificador() + ".pdf";
            String alfrescoId = cmisService.createFile(documentName, dehuAnexos.getContenido());
            notificationExtraData.getIdsAlfresco().add(alfrescoId);
            dehuAnexos.setIdAlfresco(alfrescoId);

            xemService.createXemTramitAndXemTxtByFile(documentName, alfrescoId, notificationExtraData);
            notificationExtraData.incrementCurrentTramitNumber();

            repository.save(dehuAnexos);
        } catch (Exception e) {
            LOGGER.error("Error al obtener el anexo vía URL: " + anexo.getEnlaceDocumento(), e);
        }

    }

    private String manageDocument(RespuestaConsultaAnexos consultaAnexos, String documentName) {
        return cmisService.createFile(documentName, consultaAnexos.getDocumento().getContenido().getValue());
    }

}
