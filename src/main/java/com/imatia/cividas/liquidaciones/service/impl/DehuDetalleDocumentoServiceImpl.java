package com.imatia.cividas.liquidaciones.service.impl;

import com.imatia.cividas.liquidaciones.service.CmisService;
import com.imatia.cividas.liquidaciones.service.DehuDetalleDocumentoService;
import com.imatia.cividas.liquidaciones.model.DehuDetalleDocumento;
import com.imatia.cividas.liquidaciones.model.DehuDocumentoZip;
import com.imatia.cividas.liquidaciones.model.DehuRespuestaPeticionAcceso;
import com.imatia.cividas.liquidaciones.service.utils.FileService;
import com.imatia.cividas.liquidaciones.model.NotificationExtraData;
import com.imatia.cividas.liquidaciones.service.utils.XemService;
import com.imatia.cividas.registro.lema.wsdl.respuestapeticionacceso.DetalleDocumento;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;
import java.util.Set;

@Service
public class DehuDetalleDocumentoServiceImpl implements DehuDetalleDocumentoService {

    private final CmisService cmisService;
    private final FileService fileService;
    private final XemService xemService;

    public DehuDetalleDocumentoServiceImpl(CmisService cmisService, FileService fileService, XemService xemService) {
        this.cmisService = cmisService;
        this.fileService = fileService;
        this.xemService = xemService;
    }

    @Override
    public void manageDocument(DehuDetalleDocumento dehuDetalleDocumento, DetalleDocumento documento, DehuRespuestaPeticionAcceso dehuRespuestaPeticionAcceso, NotificationExtraData notificationExtraData) throws IOException {
        String alfrescoDocumentId = null;
        if (documento.getContenido() != null) {
        	
        	String documentName = "documento_" + dehuDetalleDocumento.getDehuRespuestaPeticionAcceso().getIdentificador() + fileService.extractFileExtension(dehuDetalleDocumento.getNombre());
            alfrescoDocumentId = cmisService.createFile(documentName, documento.getContenido().getValue());
            
            if (fileService.isZipMimeType(documento.getMimeType())) {
                List<DehuDocumentoZip> dehuDocumentoZipList = fileService.extraerDocumentosDeZip(documento.getContenido().getValue());
                dehuDocumentoZipList.forEach(dehuDocumentoZip -> {
                    dehuDocumentoZip.setDehuDetalleDocumentoId(dehuDetalleDocumento);

                    Set<DehuDocumentoZip> dehuDocumentoZipSet = dehuDetalleDocumento.getDehuDocumentoZips();
                    dehuDocumentoZipSet.add(dehuDocumentoZip);

                    String zipFileDocumentName = "documento_" + dehuDocumentoZipSet.size() + "_" + dehuDetalleDocumento.getDehuRespuestaPeticionAcceso().getIdentificador() + fileService.extractFileExtension(dehuDocumentoZip.getNombre());
                    dehuDetalleDocumento.setDehuDocumentoZips(dehuDocumentoZipSet);

                    var alfrescoId = cmisService.createFile(zipFileDocumentName, dehuDocumentoZip.getContenido());
                    notificationExtraData.getIdsAlfresco().add(alfrescoId);

                    dehuDocumentoZip.setAlfrescoId(alfrescoId);
                    xemService.createXemTramitAndXemTxtByFile(zipFileDocumentName, alfrescoId, notificationExtraData);
                    notificationExtraData.incrementCurrentTramitNumber();
                });
                return;
            }

            notificationExtraData.getIdsAlfresco().add(alfrescoDocumentId);
            dehuDetalleDocumento.setAlfrescoId(alfrescoDocumentId);

            xemService.createXemTramitAndXemTxtByFile(documentName, alfrescoDocumentId, notificationExtraData);
            notificationExtraData.incrementCurrentTramitNumber();

            return;
        }

        DetalleDocumento downloadDocument = fileService.downloadFileByUrl(documento.getEnlaceDocumento(), dehuDetalleDocumento);
        if (downloadDocument != null) {
            String documentName = "documento_" + dehuDetalleDocumento.getDehuRespuestaPeticionAcceso().getIdentificador() + fileService.extractFileExtension(downloadDocument.getNombre());
            alfrescoDocumentId = cmisService.createFile(documentName, downloadDocument.getContenido().getValue());
            notificationExtraData.getIdsAlfresco().add(alfrescoDocumentId);
            xemService.createXemTramitAndXemTxtByFile(documentName, alfrescoDocumentId, notificationExtraData);
            notificationExtraData.incrementCurrentTramitNumber();
        }
        dehuDetalleDocumento.setAlfrescoId(alfrescoDocumentId);

    }
    
    @Override
    public void manageDocumentRealizadas(DehuDetalleDocumento dehuDetalleDocumento,
			com.imatia.cividas.registro.lema.wsdl.consultarealizadas.DetalleDocumento documento,
			DehuRespuestaPeticionAcceso dehuRespuestaPeticionAcceso, NotificationExtraData notificationExtraData)
			throws IOException {
    	
    	String alfrescoDocumentId = null;
        if (documento.getContenido() != null) {
        	
        	String documentName = "documento_" + dehuDetalleDocumento.getDehuRespuestaPeticionAcceso().getIdentificador() + fileService.extractFileExtension(dehuDetalleDocumento.getNombre());
            alfrescoDocumentId = cmisService.createFile(documentName, documento.getContenido().getContenido().getValue());
            
            if (fileService.isZipMimeType(documento.getMimeType())) {
                List<DehuDocumentoZip> dehuDocumentoZipList = fileService.extraerDocumentosDeZip(documento.getContenido().getContenido().getValue());
                dehuDocumentoZipList.forEach(dehuDocumentoZip -> {
                    dehuDocumentoZip.setDehuDetalleDocumentoId(dehuDetalleDocumento);

                    Set<DehuDocumentoZip> dehuDocumentoZipSet = dehuDetalleDocumento.getDehuDocumentoZips();
                    dehuDocumentoZipSet.add(dehuDocumentoZip);

                    String zipFileDocumentName = "documento_" + dehuDocumentoZipSet.size() + "_" + dehuDetalleDocumento.getDehuRespuestaPeticionAcceso().getIdentificador() + fileService.extractFileExtension(dehuDocumentoZip.getNombre());
                    dehuDetalleDocumento.setDehuDocumentoZips(dehuDocumentoZipSet);

                    var alfrescoId = cmisService.createFile(zipFileDocumentName, dehuDocumentoZip.getContenido());
                    notificationExtraData.getIdsAlfresco().add(alfrescoId);

                    dehuDocumentoZip.setAlfrescoId(alfrescoId);
                    xemService.createXemTramitAndXemTxtByFile(zipFileDocumentName, alfrescoId, notificationExtraData);
                    notificationExtraData.incrementCurrentTramitNumber();
                });
                return;
            }

            notificationExtraData.getIdsAlfresco().add(alfrescoDocumentId);
            dehuDetalleDocumento.setAlfrescoId(alfrescoDocumentId);

            xemService.createXemTramitAndXemTxtByFile(documentName, alfrescoDocumentId, notificationExtraData);
            notificationExtraData.incrementCurrentTramitNumber();

            return;
        }

        DetalleDocumento downloadDocument = fileService.downloadFileByUrl(documento.getEnlaceDocumento(), dehuDetalleDocumento);
        if (downloadDocument != null) {
            String documentName = "documento_" + dehuDetalleDocumento.getDehuRespuestaPeticionAcceso().getIdentificador() + fileService.extractFileExtension(downloadDocument.getNombre());
            alfrescoDocumentId = cmisService.createFile(documentName, downloadDocument.getContenido().getValue());
            notificationExtraData.getIdsAlfresco().add(alfrescoDocumentId);
            xemService.createXemTramitAndXemTxtByFile(documentName, alfrescoDocumentId, notificationExtraData);
            notificationExtraData.incrementCurrentTramitNumber();
        }
        dehuDetalleDocumento.setAlfrescoId(alfrescoDocumentId);
    }

}
