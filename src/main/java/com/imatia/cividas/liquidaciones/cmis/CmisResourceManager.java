package com.imatia.cividas.liquidaciones.cmis;

import org.apache.chemistry.opencmis.client.api.*;
import org.apache.chemistry.opencmis.client.runtime.SessionFactoryImpl;
import org.apache.chemistry.opencmis.commons.PropertyIds;
import org.apache.chemistry.opencmis.commons.SessionParameter;
import org.apache.chemistry.opencmis.commons.data.ContentStream;
import org.apache.chemistry.opencmis.commons.enums.BindingType;
import org.apache.chemistry.opencmis.commons.enums.VersioningState;
import org.apache.chemistry.opencmis.commons.exceptions.CmisBaseException;
import org.apache.chemistry.opencmis.commons.exceptions.CmisContentAlreadyExistsException;
import org.apache.chemistry.opencmis.commons.exceptions.CmisObjectNotFoundException;
import org.apache.chemistry.opencmis.commons.impl.dataobjects.ContentStreamImpl;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.net.URLConnection;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * Clase que maneja el la comunicación con CMIS.
 */
@Component
public final class CmisResourceManager {

    private final Logger LOGGER = LoggerFactory.getLogger(CmisResourceManager.class);

    private final String WORKSPACE_SPACESTORE = "workspace://SpacesStore/";

    private final String CMIS_FOLDER = "cmis:folder";

    private final String CMIS_DOCUMENT = "cmis:document";

    public final String KEY_ID_ALFRESCO = "IdAlfrescoDocument";

    public final String KEY_FOLDER_ALFRESCO = "folderAlfrescoDocument";

    private Session currentSession;

    public CmisResourceManager() {
    }

    public Session getCurrentSession() {
        return currentSession;
    }

    public void setCurrentSession(Session currentSession) {
        this.currentSession = currentSession;
    }

    /**
     * Obtiene del servidor el documento recicibido
     *
     * @param uri        URI del conector CMIS del repositorio
     * @param user       usuario
     * @param password   contrase�a
     * @param idDocument el identificador interno en el repositorio que se quiere
     *                   recuperar
     * @return Mapa con el id del documento insertado y la ruta en alfresco donde se
     * inserta
     */
    public DocumentRepo getDocumentFromCMIS(String uri, String user, String password, String idDocument) {
        try {
            byte[] bytes = null;

            Session session = obtainSessionFromCmisServer(uri, user, password);

            CmisObject cmisObject;
            cmisObject = session.getObject(WORKSPACE_SPACESTORE + idDocument);

            if (cmisObject instanceof Document) {
                Document document = (Document) cmisObject;
                ContentStream contentStream = document.getContentStream();
                InputStream stream = contentStream.getStream();
                bytes = IOUtils.toByteArray(stream);
                return new DocumentRepo(bytes, contentStream.getFileName());
            } else if (cmisObject instanceof Folder) {
                throw new RuntimeException("CMIS: Ha enviado un identificador de registro no v�lido.");
            } else {
                throw new RuntimeException(String.format("CMIS: Archivo %s no encontrado.", idDocument));
            }
        } catch (IOException e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }

    /**
     * Inserta el documento en el repositorio de documentos a traves del conector
     * CMIS
     *
     * @param uri              URI del conector CMIS del repositorio
     * @param user             usuario
     * @param password         contrase�a
     * @param uuidParentFolder uuid de la carpeta raiz en la que se va a operar
     * @param document         documento a subir en bytes
     * @param documentName     nombre del documento
     * @param folderName       nombre de la carpeta que se crear� para alojar el
     *                         documento.
     * @return Mapa con el id del documento insertado y la ruta en alfresco donde se
     * inserta
     */
    public Map<String, String> insertDocumentCMIS(String uri, String user, String password,
                                                  String uuidParentFolder, byte[] document, String documentName, String folderName) {
        HashMap<String, String> response = new HashMap<String, String>();

        Session session = obtainSessionFromCmisServer(uri, user, password);

        CmisObject cmisObject;
        try {
            cmisObject = session.getObject(WORKSPACE_SPACESTORE + uuidParentFolder);
        } catch (CmisBaseException e) {
            String msg = String.format("CMIS: Carpeta madre %s no encontrada en repositorio cmis.", uuidParentFolder);
            throw new RuntimeException(msg);
        }

        if (cmisObject instanceof Folder) {
            Folder rootFolder = (Folder) cmisObject;
            Folder folder = createFolderIdDoesntExist(rootFolder, session, folderName);
            if (folder != null) {
                String idDocument = createDocument(session, rootFolder, folder, folderName, document, documentName);
                response.put(KEY_ID_ALFRESCO,
                        StringUtils.split(StringUtils.replaceIgnoreCase(idDocument, WORKSPACE_SPACESTORE, ""), ";")[0]);
                response.put(KEY_FOLDER_ALFRESCO, folder.getPath());
                return response;
            }
            throw new RuntimeException(String.format("CMIS: La carpeta %s no ha podido ser creada", rootFolder));
        } else {
            throw new RuntimeException(String.format("CMIS: Carpeta de destino %s no encontrada", uuidParentFolder));
        }
    }

    /**
     * Inserta el documento en el repositorio de documentos a través del conector
     * CMIS
     *
     * @param uri        URI del conector CMIS del repositorio
     * @param user       usuario
     * @param password   contraseña
     * @param idDocument identificador interno en el servidor cmis
     * @param newContent array de bytes con el contenido del documento que se
     *                   actualizar
     */
    public void updateDocumentCMIS(String uri, String user, String password, String idDocument,
                                   byte[] newContent) {

        Session session = obtainSessionFromCmisServer(uri, user, password);
        CmisObject cmisObjectOldDocument;
        cmisObjectOldDocument = session.getObject(WORKSPACE_SPACESTORE + idDocument);
        if (cmisObjectOldDocument instanceof Document) {
            Document doc = (Document) cmisObjectOldDocument;
            // Now update it with a new version
            if (doc.getAllowableActions().getAllowableActions()
                    .contains(org.apache.chemistry.opencmis.commons.enums.Action.CAN_CHECK_OUT)) {
                doc.refresh();
                ObjectId idOfCheckedOutDocument = doc.checkOut();
                Document pwc = (Document) session.getObject(idOfCheckedOutDocument);
                InputStream stream = new ByteArrayInputStream(newContent);
                ContentStream contentStream = session.getObjectFactory().createContentStream(
                        doc.getContentStream().getFileName(), Long.valueOf(newContent.length),
                        cmisObjectOldDocument.getProperty(PropertyIds.CONTENT_STREAM_MIME_TYPE).getValue(), stream);
                ObjectId objectId = pwc.checkIn(false, null, contentStream,
                        "Modificación del fichero desde Órganos colegiados");
                doc = (Document) session.getObject(objectId);
            }
        }
    }

    /**
     * Elimina del servidor el documento recicibido
     *
     * @param uri        URI del conector CMIS del repositorio
     * @param user       usuario
     * @param password   contrase�a
     * @param idDocument el identificador interno en el repositorio que se quiere
     *                   recuperar
     */
    public void deleteDocumentFromCMIS(String uri, String user, String password, String idDocument) {

        Session session = obtainSessionFromCmisServer(uri, user, password);

        CmisObject cmisObject;
        try {
            cmisObject = session.getObject(WORKSPACE_SPACESTORE + idDocument);
            cmisObject.delete(true);
        } catch (CmisBaseException e) {
            if (e instanceof CmisObjectNotFoundException) {
                LOGGER.warn(
                        String.format("CMIS: El archivo a eliminar %s ya no existe en el servdior cmis.", idDocument));
            } else {
                throw new RuntimeException(e);
            }
        }
    }

    private Session obtainSessionFromCmisServer(String uri, String user, String password) {
        Session session = getCurrentSession();
        if (session == null) {
            session = inicializeCMISSession(uri, user, password);
			setCurrentSession(session);
        }
        return session;
    }

    private Folder createFolderIdDoesntExist(Folder rootFolder, Session session, String folderName) {
        List<String> folderNames = obtainFolderNameInList(folderName);
        Folder currentFolder = null;
        Folder lastFolder = rootFolder;
        for (int i = 0; i < folderNames.size(); i++) {
            String currentFolderPath = buildCurrentFolderName(folderNames, i);
            try {
                CmisObject cmisObject;
                cmisObject = session.getObjectByPath(rootFolder.getPath() + currentFolderPath);
                lastFolder = (Folder) cmisObject;
            } catch (CmisObjectNotFoundException e) {
                Map<String, Object> properties = new HashMap<>();
                properties.put(PropertyIds.OBJECT_TYPE_ID, CMIS_FOLDER);
                properties.put(PropertyIds.NAME, folderNames.get(i));
                try {
                    currentFolder = lastFolder.createFolder(properties);
                    lastFolder = currentFolder;
                } catch (CmisContentAlreadyExistsException ccaee) {
                    throw new RuntimeException(
                            String.format("CMIS: Carpeta %s ya existe.", rootFolder.getPath() + currentFolderPath));
                }
            }
        }
        return lastFolder;
    }

    private List<String> obtainFolderNameInList(String folderName) {
        String folderNameTmp = StringUtils.replace(StringUtils.replace(folderName, "\\", "/"), File.separator, "/");
        return Arrays.asList(StringUtils.split(folderNameTmp, "/"));
    }

    private String buildCurrentFolderName(List<String> folderNames, int index) {
        String path = "";
        for (int i = 0; i < folderNames.size(); i++) {
            path = path + "/" + folderNames.get(i);
            if (i == index)
                return path;
        }
        return path;
    }

    private String createDocument(Session session, Folder rootFolder, Folder folder, String folderPath,
                                  byte[] document, String documentName) {

        // properties
        Map<String, Object> properties = new HashMap<>();
        properties.put(PropertyIds.OBJECT_TYPE_ID, CMIS_DOCUMENT);
        String mimeType = URLConnection.guessContentTypeFromName(documentName);
        if(StringUtils.isEmpty(mimeType)) {
        	try {
				mimeType = URLConnection.guessContentTypeFromStream(new ByteArrayInputStream(document));
			} catch (IOException e) {
				
				throw new RuntimeException(e);
			}
        }
        if(StringUtils.isEmpty(mimeType)) {
        	throw new RuntimeException("CMIS: No se ha podido inferir el tipo mime del anexo, el nombre del anexo es '" + documentName + "'");
        }
        properties.put(PropertyIds.CONTENT_STREAM_MIME_TYPE, mimeType);
        properties.put(PropertyIds.NAME, documentName);

        // content
        InputStream stream = new ByteArrayInputStream(document);
        ContentStream contentStream = new ContentStreamImpl(documentName, BigInteger.valueOf(document.length),
                mimeType, stream);

        // create a major version
        Document newDoc = null;
        try {
            CmisObject cmisObject;
            cmisObject = session.getObjectByPath(rootFolder.getPath() + folderPath + "/" + documentName);
            cmisObject.delete(true);
            try {
                newDoc = folder.createDocument(properties, contentStream, VersioningState.MAJOR);
                return newDoc.getId();
            } catch (CmisBaseException e) {
                String msg = String.format("CMIS: No se ha podido actualizar el archivo %s en la carpeta %s",
                        documentName, folderPath);
                throw new RuntimeException(msg, e);
            }
        } catch (CmisBaseException e) {
            newDoc = folder.createDocument(properties, contentStream, VersioningState.MAJOR);
            return newDoc.getId();
        }

    }

    private Session inicializeCMISSession(String uri, String user, String password) {
        LOGGER.info("Starting connection with document CMIS repository");
        Session session = null;
        // default factory implementation
        SessionFactory factory = SessionFactoryImpl.newInstance();
        Map<String, String> parameter = new HashMap<String, String>();

        // PROPERTIES
        parameter.put(SessionParameter.USER, user);
        parameter.put(SessionParameter.PASSWORD, password);
        parameter.put(SessionParameter.ATOMPUB_URL, uri);
        parameter.put(SessionParameter.BINDING_TYPE, BindingType.ATOMPUB.value());
        parameter.put(SessionParameter.OBJECT_FACTORY_CLASS, "org.alfresco.cmis.client.impl.AlfrescoObjectFactoryImpl");

        // check if we have a repository ID
        List<Repository> repositories = factory.getRepositories(parameter);
        session = repositories.get(0).createSession();

        return session;

    }
}