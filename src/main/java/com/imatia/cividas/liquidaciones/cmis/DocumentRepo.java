package com.imatia.cividas.liquidaciones.cmis;

import java.io.Serializable;

public class DocumentRepo implements Serializable{

	private static final long serialVersionUID = -1429436788008822689L;
	
	private byte[] document;
	private String documentName;
	
	public DocumentRepo(byte[] document, String documentName) {
		super();
		this.document = document;
		this.documentName = documentName;
	}
	
	public byte[] getDocument() {
		return document;
	}
	
	public void setDocument(byte[] document) {
		this.document = document;
	}
	
	public String getDocumentName() {
		return documentName;
	}
	
	public void setDocumentName(String documentName) {
		this.documentName = documentName;
	}
}
