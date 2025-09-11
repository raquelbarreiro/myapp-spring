package com.imatia.cividas.liquidaciones.service;

import com.imatia.cividas.liquidaciones.cmis.DocumentRepo;

public interface CmisService {

	String createFile(String documentName, byte[] documentContent);

	String getDocumentSize(String id);

	DocumentRepo downloadDocument(String id);
}
