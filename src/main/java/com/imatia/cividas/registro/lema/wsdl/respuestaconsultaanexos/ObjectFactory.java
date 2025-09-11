
package com.imatia.cividas.registro.lema.wsdl.respuestaconsultaanexos;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the es.gob.administracion.punto_unico_notificaciones.respuestaconsultaanexos package. 
 * <p>An ObjectFactory allows you to programatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private final static QName _RespuestaConsultaAnexos_QNAME = new QName("http://administracion.gob.es/punto-unico-notificaciones/respuestaConsultaAnexos", "RespuestaConsultaAnexos");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: es.gob.administracion.punto_unico_notificaciones.respuestaconsultaanexos
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link RespuestaConsultaAnexos }
     * 
     */
    public RespuestaConsultaAnexos createRespuestaConsultaAnexos() {
        return new RespuestaConsultaAnexos();
    }

    /**
     * Create an instance of {@link DocumentoAnexo }
     * 
     */
    public DocumentoAnexo createDocumentoAnexo() {
        return new DocumentoAnexo();
    }

    /**
     * Create an instance of {@link Contenido }
     * 
     */
    public Contenido createContenido() {
        return new Contenido();
    }

    /**
     * Create an instance of {@link Opciones }
     * 
     */
    public Opciones createOpciones() {
        return new Opciones();
    }

    /**
     * Create an instance of {@link Opcion }
     * 
     */
    public Opcion createOpcion() {
        return new Opcion();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link RespuestaConsultaAnexos }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link RespuestaConsultaAnexos }{@code >}
     */
    @XmlElementDecl(namespace = "http://administracion.gob.es/punto-unico-notificaciones/respuestaConsultaAnexos", name = "RespuestaConsultaAnexos")
    public JAXBElement<RespuestaConsultaAnexos> createRespuestaConsultaAnexos(RespuestaConsultaAnexos value) {
        return new JAXBElement<RespuestaConsultaAnexos>(_RespuestaConsultaAnexos_QNAME, RespuestaConsultaAnexos.class, null, value);
    }

}
