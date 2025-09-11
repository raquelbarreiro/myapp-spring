CREATE TABLE expedientes:informix.dehu_localiza_response (
    id VARCHAR(36) NOT NULL,
    code INT,
    descripcion_codigo VARCHAR(255),
    descripcion_respuesta VARCHAR(255),
    nif_peticion VARCHAR(255),
    fecha_solicitud DATETIME YEAR TO FRACTION(3),
    PRIMARY KEY (id)
    );


CREATE TABLE expedientes:informix.dehu_detalle_documento (
    id VARCHAR(36) NOT NULL,
    nombre VARCHAR(255),
    code INT,
    descripcion_codigo VARCHAR(255),
    alfresco_id VARCHAR(255),
    hash_documento VARCHAR(255),
    algoritmo_hash_documento VARCHAR(255),
    mime_type VARCHAR(255),
    metadatos TEXT,
    enlace_documento VARCHAR(255),
    referencia_documento VARCHAR(255),
    referencia_pdf_acuse VARCHAR(255),
    csv_resguardo VARCHAR(255),
    PRIMARY KEY (id)
    );

CREATE TABLE expedientes:informix.dehu_documento_acuse (
    id VARCHAR(36) NOT NULL,
    id_alfresco VARCHAR(255),
    PRIMARY KEY (id)
    );

CREATE TABLE expedientes:informix.dehu_respuesta_peticion_acceso (
    id VARCHAR(36) PRIMARY KEY,
    localiza_response VARCHAR(36),
    code INT,
    code_description VARCHAR(255),
    fecha_evento DATETIME YEAR TO FRACTION(3),
    identificador VARCHAR(255),
    codigo_origen BIGINT,
    concepto VARCHAR(255),
    descripcion VARCHAR(255),
    codigo_organismo_emisor VARCHAR(255),
    nombre_organismo_emisor VARCHAR(255),
    nif_organismo_emisor VARCHAR(36),
    codigo_organismo_emisor_raiz VARCHAR(255),
    nombre_organismo_emisor_raiz VARCHAR(255),
    nif_organismo_emisor_raiz VARCHAR(36),
    fecha_puesta_disposicion DATETIME YEAR TO FRACTION(3),
    tipo_de_envio VARCHAR(255),
    nif_titular VARCHAR(36),
    nombre_titular VARCHAR(255),
    vinculo VARCHAR(36),
    documento VARCHAR(36),
    dehu_documento_acuse varchar(36),
    FOREIGN KEY (documento) REFERENCES dehu_detalle_documento (id),
    FOREIGN KEY (dehu_documento_acuse) REFERENCES dehu_documento_acuse (id),
    FOREIGN KEY (localiza_response) REFERENCES dehu_localiza_response(id)
    );



CREATE TABLE expedientes:informix.dehu_anexos (
    id VARCHAR(36) PRIMARY KEY,
    id_alfresco VARCHAR(255),
    code INT,
    descripcion_codigo VARCHAR(255),
    mime_type VARCHAR(255),
    metadatos VARCHAR(255),
    dehu_respuesta_peticion_acceso_id VARCHAR(36),
    FOREIGN KEY (dehu_respuesta_peticion_acceso_id) REFERENCES dehu_respuesta_peticion_acceso(id)
    );


CREATE TABLE expedientes:informix.dehu_documento_zip (
    id VARCHAR(36) PRIMARY KEY,
    alfresco_id VARCHAR(255),
    nombre VARCHAR(255),
    mime_type VARCHAR(255),
    dehu_detalle_documento_id VARCHAR(36),
    FOREIGN KEY (dehu_detalle_documento_id) REFERENCES dehu_detalle_documento(id)
    );