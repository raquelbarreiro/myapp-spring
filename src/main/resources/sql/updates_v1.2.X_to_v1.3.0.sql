CREATE TABLE expedientes:informix.dehu_ultima_ejecucion (
	ultima_ejecucion datetime year to fraction(5)
);

ALTER TABLE expedientes:informix.dehu_localiza_response ADD tipo VARCHAR(255) NOT NULL default 'localiza';

ALTER TABLE expedientes:informix.dehu_respuesta_peticion_acceso ADD tipo VARCHAR(255) NOT NULL default 'peticionAcceso';

ALTER TABLE expedientes:informix.dehu_respuesta_peticion_acceso ADD num_doc_xem VARCHAR(255);

CREATE TABLE expedientes:informix.dehu_respuesta_peticion_acceso_reintentos (
    identificador VARCHAR(255) NOT NULL,
    tipo varchar(50) DEFAULT 'peticionAcceso',
    num_reintentos integer default 0,
    PRIMARY KEY (identificador)    
);

ALTER TABLE expedientes:informix.dehu_respuesta_peticion_acceso_reintentos ADD localiza_response VARCHAR(36);
ALTER TABLE informix.dehu_respuesta_peticion_acceso_reintentos ADD CONSTRAINT (FOREIGN KEY (localiza_response) REFERENCES informix.dehu_localiza_response(id));
ALTER TABLE expedientes:informix.dehu_respuesta_peticion_acceso_reintentos ADD codigo_origen BIGINT;
ALTER TABLE expedientes:informix.dehu_respuesta_peticion_acceso_reintentos ADD concepto VARCHAR(255);
ALTER TABLE expedientes:informix.dehu_respuesta_peticion_acceso_reintentos ADD descripcion VARCHAR(255);
ALTER TABLE expedientes:informix.dehu_respuesta_peticion_acceso_reintentos ADD codigo_organismo_emisor VARCHAR(255);
ALTER TABLE expedientes:informix.dehu_respuesta_peticion_acceso_reintentos ADD nombre_organismo_emisor VARCHAR(255);
ALTER TABLE expedientes:informix.dehu_respuesta_peticion_acceso_reintentos ADD nif_organismo_emisor VARCHAR(36);
ALTER TABLE expedientes:informix.dehu_respuesta_peticion_acceso_reintentos ADD codigo_organismo_emisor_raiz VARCHAR(255);
ALTER TABLE expedientes:informix.dehu_respuesta_peticion_acceso_reintentos ADD nombre_organismo_emisor_raiz VARCHAR(255);
ALTER TABLE expedientes:informix.dehu_respuesta_peticion_acceso_reintentos ADD nif_organismo_emisor_raiz VARCHAR(36);
ALTER TABLE expedientes:informix.dehu_respuesta_peticion_acceso_reintentos ADD fecha_puesta_disposicion DATETIME YEAR TO FRACTION(3);
ALTER TABLE expedientes:informix.dehu_respuesta_peticion_acceso_reintentos ADD tipo_de_envio VARCHAR(255);
ALTER TABLE expedientes:informix.dehu_respuesta_peticion_acceso_reintentos ADD nif_titular VARCHAR(36);
ALTER TABLE expedientes:informix.dehu_respuesta_peticion_acceso_reintentos ADD nombre_titular VARCHAR(255);
ALTER TABLE expedientes:informix.dehu_respuesta_peticion_acceso_reintentos ADD vinculo VARCHAR(36);

WITH latest AS (
    SELECT identificador,
           tipo,
           fecha_evento,
           localiza_response,
           codigo_origen,
           concepto,
           descripcion,
           codigo_organismo_emisor,
           nombre_organismo_emisor,
           nif_organismo_emisor,
           codigo_organismo_emisor_raiz,
           nombre_organismo_emisor_raiz,
           nif_organismo_emisor_raiz,
           fecha_puesta_disposicion,
           tipo_de_envio,
           nif_titular,
           nombre_titular,
           vinculo,
           ROW_NUMBER() OVER (PARTITION BY identificador, tipo ORDER BY fecha_evento DESC) AS rn
    FROM dehu_respuesta_peticion_acceso
)
UPDATE dehu_respuesta_peticion_acceso_reintentos reint
SET localiza_response = latest.localiza_response,
    codigo_origen = latest.codigo_origen,
    concepto = latest.concepto,
    descripcion = latest.descripcion,
    codigo_organismo_emisor = codigo_organismo_emisor,
    nombre_organismo_emisor = latest.nombre_organismo_emisor,
    nif_organismo_emisor = latest.nif_organismo_emisor,
    codigo_organismo_emisor_raiz = latest.codigo_organismo_emisor_raiz,
    nombre_organismo_emisor_raiz = latest.nombre_organismo_emisor_raiz,
    nif_organismo_emisor_raiz = latest.nif_organismo_emisor_raiz,
    fecha_puesta_disposicion = latest.fecha_puesta_disposicion,
    tipo_de_envio = latest.tipo_de_envio,
    nif_titular = latest.nif_titular,
    nombre_titular = latest.nombre_titular,
    vinculo = latest.vinculo
FROM latest
WHERE latest.rn = 1
  AND reint.identificador = latest.identificador
  AND reint.tipo = latest.tipo;
  
