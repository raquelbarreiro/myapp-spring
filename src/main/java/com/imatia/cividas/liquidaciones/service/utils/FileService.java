package com.imatia.cividas.liquidaciones.service.utils;

import com.imatia.cividas.liquidaciones.model.exceptions.DocumentServerException;
import com.imatia.cividas.liquidaciones.model.exceptions.InvalidContentTypeException;
import com.imatia.cividas.liquidaciones.service.DehuDetalleDocumentoService;
import com.imatia.cividas.liquidaciones.determiner.MimeTypeDeterminer;
import com.imatia.cividas.liquidaciones.model.DehuAnexos;
import com.imatia.cividas.liquidaciones.model.DehuDetalleDocumento;
import com.imatia.cividas.liquidaciones.model.DehuDocumentoZip;
import com.imatia.cividas.registro.lema.wsdl.respuestapeticionacceso.Contenido;
import com.imatia.cividas.registro.lema.wsdl.respuestapeticionacceso.DetalleDocumento;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

@Service
public class FileService {

    private static final Logger LOGGER = LoggerFactory.getLogger(DehuDetalleDocumentoService.class);

    public DetalleDocumento downloadFileByUrl(String urlStr, DehuDetalleDocumento dehuDetalleDocumento) {
        DetalleDocumento detalle = new DetalleDocumento();
        HttpURLConnection connection = null;
        try {
            connection = createHttpConnection(urlStr);
            int responseCode = connection.getResponseCode();

            if (!(responseCode == HttpURLConnection.HTTP_OK)) {
                logAndSetErrorDetails(dehuDetalleDocumento, "Document server returned non-OK status: ", responseCode);
                throw new DocumentServerException("No ha podido descargarse el documento de la notificación. Error: " + responseCode);
            }

            if (connection.getContentType() != null && connection.getContentType().toLowerCase().contains("text/html")) {
                logAndSetErrorDetails(dehuDetalleDocumento, "Document is of invalid content type: text/html. Error: ", responseCode);
                throw new InvalidContentTypeException("No ha podido descargarse el documento de la notificación");
            }

            byte[] fileContent = readFileContent(connection);
            setDetalleProperties(detalle, fileContent, urlStr);
        } catch (InvalidContentTypeException | DocumentServerException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Error inesperado al descargar un documento vía URL.", e);
        } finally {
            if (connection != null) {
                connection.disconnect();
            }
        }
        return detalle;
    }

    public void downloadAnexoFileByUrl(String urlStr, DehuAnexos dehuAnexos) {
        HttpURLConnection connection = null;
        try {
            connection = createHttpConnection(urlStr);
            int responseCode = connection.getResponseCode();

            if (!(responseCode == HttpURLConnection.HTTP_OK)) {
                logAndSetErrorDetails(dehuAnexos, "Document server returned non-OK status: ", responseCode);
                throw new DocumentServerException("No ha podido descargarse el documento de la notificación. Error: " + responseCode);
            }

            if (connection.getContentType() != null && connection.getContentType().toLowerCase().contains("text/html")) {
                logAndSetErrorDetails(dehuAnexos, "Document is of invalid content type: text/html. Error: ", responseCode);
                throw new InvalidContentTypeException("No ha podido descargarse el documento de la notificación");
            }

            byte[] fileContent = readFileContent(connection);
            dehuAnexos.setContenido(fileContent);

        } catch (InvalidContentTypeException | DocumentServerException e) {
            throw e;
        } catch (Exception e) {
            LOGGER.error("Error inesperado al descargar un documento anexo vía URL.", e);
        } finally {
            if (connection != null) {
                connection.disconnect();
            }
        }
    }

    public boolean isZipMimeType(String mimeType) {
        return "application/zip".equals(mimeType);
    }

    public List<DehuDocumentoZip> extraerDocumentosDeZip(byte[] zipBytes) throws IOException {
        List<DehuDocumentoZip> documentos = new ArrayList<>();

        try (ZipInputStream zipStream = new ZipInputStream(new ByteArrayInputStream(zipBytes))) {
            ZipEntry entry;
            while ((entry = zipStream.getNextEntry()) != null) {
                // Ignorar directorios
                if (!entry.isDirectory()) {
                    ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
                    byte[] buffer = new byte[1024];
                    int length;
                    while ((length = zipStream.read(buffer)) >= 0) {
                        outputStream.write(buffer, 0, length);
                    }

                    String mimeType = MimeTypeDeterminer.determineMimeType(entry.getName());

                    DehuDocumentoZip documento = new DehuDocumentoZip(UUID.randomUUID().toString(), entry.getName(), outputStream.toByteArray(), mimeType);
                    documentos.add(documento);
                }
            }
        }

        return documentos;
    }


    private HttpURLConnection createHttpConnection(String urlStr) throws IOException {
        URL url = new URL(urlStr);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");
        return connection;
    }

    private void logAndSetErrorDetails(DehuDetalleDocumento dehuDetalleDocumento, String errorText, int responseCode) {
        dehuDetalleDocumento.setCode(responseCode);
        dehuDetalleDocumento.setDescripcionCodigo(errorText + responseCode);
        LOGGER.error(errorText + responseCode);
    }

    private void logAndSetErrorDetails(DehuAnexos dehuAnexos, String errorText, int responseCode) {
        dehuAnexos.setDescripcionCodigo(errorText + responseCode);
        dehuAnexos.setCode(responseCode);
        LOGGER.error(errorText + responseCode);
    }

    private byte[] readFileContent(HttpURLConnection connection) throws IOException {
        try (InputStream inputStream = connection.getInputStream();
             ByteArrayOutputStream buffer = new ByteArrayOutputStream()) {

            byte[] data = new byte[16384];
            int nRead;
            while ((nRead = inputStream.read(data, 0, data.length)) != -1) {
                buffer.write(data, 0, nRead);
            }
            buffer.flush();
            return buffer.toByteArray();
        }
    }

    private void setDetalleProperties(DetalleDocumento detalle, byte[] fileContent, String urlStr) {
        Contenido newContent = new Contenido();
        newContent.setValue(fileContent);
        newContent.setHref(urlStr);

        detalle.setContenido(newContent);

        String documentName = extractFileName(urlStr);
        detalle.setNombre(documentName);
    }

    private String extractFileName(String urlStr) {
        String documentName = urlStr.substring(urlStr.lastIndexOf('/') + 1);
        return documentName.split("\\?")[0];
    }

    public String extractFileExtension(String fileName) {
        if (fileName == null || fileName.isEmpty()) {
            return "";
        }

        int indexDot = fileName.lastIndexOf('.');
        if (indexDot > 0 && indexDot < fileName.length() - 1) {
            return fileName.substring(indexDot);
        }

        return "";
    }

}
