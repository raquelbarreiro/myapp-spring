package com.imatia.cividas.liquidaciones.mapper;

import com.imatia.cividas.liquidaciones.model.DehuDetalleDocumento;
import com.imatia.cividas.registro.lema.wsdl.respuestapeticionacceso.DetalleDocumento;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.util.UUID;

@Component
public class DehuDetalleDocumentoMapper {

    public static DehuDetalleDocumento mapToSimpleDehuDetalleDocumento(DetalleDocumento detalleDocumento) {
        DehuDetalleDocumento dehuDetalleDocumento = new DehuDetalleDocumento();

        dehuDetalleDocumento.setId(UUID.randomUUID().toString());
        dehuDetalleDocumento.setNombre(detalleDocumento.getNombre());

        if (detalleDocumento.getHashDocumento() != null) {
            dehuDetalleDocumento.setHashDocumento(detalleDocumento.getHashDocumento().getHash());
            dehuDetalleDocumento.setAlgoritmoHashDocumento(detalleDocumento.getHashDocumento().getAlgoritmoHash());
        }
        dehuDetalleDocumento.setMimeType(detalleDocumento.getMimeType());
        dehuDetalleDocumento.setMetadatos(detalleDocumento.getMetadatos());
        dehuDetalleDocumento.setEnlaceDocumento(detalleDocumento.getEnlaceDocumento());

        if (detalleDocumento.getReferenciaDocumento() != null) {
            dehuDetalleDocumento.setReferenciaDocumento(new String(dehuDetalleDocumento.getReferenciaDocumento().getBytes(), StandardCharsets.UTF_8));
        }

        if (detalleDocumento.getReferenciaPdfAcuse() != null) {
            dehuDetalleDocumento.setReferenciaPdfAcuse(new String(dehuDetalleDocumento.getReferenciaPdfAcuse().getBytes(), StandardCharsets.UTF_8));
        }

        dehuDetalleDocumento.setCsvResguardo(detalleDocumento.getCsvResguardo());

        return dehuDetalleDocumento;
    }
    
    public static DehuDetalleDocumento mapRealizadasToSimpleDehuDetalleDocumento(com.imatia.cividas.registro.lema.wsdl.consultarealizadas.DetalleDocumento detalleDocumento) {
        DehuDetalleDocumento dehuDetalleDocumento = new DehuDetalleDocumento();

        dehuDetalleDocumento.setId(UUID.randomUUID().toString());
        dehuDetalleDocumento.setNombre(detalleDocumento.getNombre());

        if (detalleDocumento.getHashDocumento() != null) {
            dehuDetalleDocumento.setHashDocumento(detalleDocumento.getHashDocumento().getHash());
            dehuDetalleDocumento.setAlgoritmoHashDocumento(detalleDocumento.getHashDocumento().getAlgoritmoHash());
        }
        dehuDetalleDocumento.setMimeType(detalleDocumento.getMimeType());
        dehuDetalleDocumento.setMetadatos(detalleDocumento.getMetadatos());
        dehuDetalleDocumento.setEnlaceDocumento(detalleDocumento.getEnlaceDocumento());

        dehuDetalleDocumento.setCsvResguardo(detalleDocumento.getCsvResguardo());

        return dehuDetalleDocumento;
    }


}
