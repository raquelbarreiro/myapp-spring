package com.imatia.cividas.liquidaciones.service.impl;

import java.util.Map;

import com.imatia.cividas.liquidaciones.service.CmisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.imatia.cividas.liquidaciones.cmis.CmisResourceManager;
import com.imatia.cividas.liquidaciones.cmis.DocumentRepo;

@Service
public class CmisServiceImpl implements CmisService {

	@Value("${dehu.service.alfresco.uri}")
	private String uri;

	@Value("${dehu.service.alfresco.user}")
	private String user;

	@Value("${dehu.service.alfresco.password}")
	private String password;

	@Value("${dehu.service.alfresco.uuidParentFolder}")
	private String uuidParentFolder;

	private final CmisResourceManager cmisResourceManager;

	@Autowired
	public CmisServiceImpl(CmisResourceManager cmisResourceManager) {
		this.cmisResourceManager = cmisResourceManager;
	}


	@Override
	public String createFile(String documentName, byte[] documentContent) {
		Map<String, String> response = cmisResourceManager.insertDocumentCMIS(uri, user, password, uuidParentFolder, documentContent, documentName, "");
		return response.get(cmisResourceManager.KEY_ID_ALFRESCO);
	}

	@Override
	public String getDocumentSize(String id) {

		DocumentRepo document = cmisResourceManager.getDocumentFromCMIS(uri, user, password, id);
		return String.valueOf(document.getDocument().length);
	}

	@Override
	public DocumentRepo downloadDocument(String id) {

		return cmisResourceManager.getDocumentFromCMIS(uri, user, password, id);
	}
}
