
package com.imatia.cividas.registro.lema.wsdl.respuestapeticionacceso;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the es.gob.administracion.punto_unico_notificaciones.respuestapeticionacceso package. 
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

    private final static QName _RespuestaPeticionAcceso_QNAME = new QName("http://administracion.gob.es/punto-unico-notificaciones/respuestaPeticionAcceso", "RespuestaPeticionAcceso");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: es.gob.administracion.punto_unico_notificaciones.respuestapeticionacceso
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link RespuestaPeticionAcceso }
     * 
     */
    public RespuestaPeticionAcceso createRespuestaPeticionAcceso() {
        return new RespuestaPeticionAcceso();
    }

    /**
     * Create an instance of {@link Contenido }
     * 
     */
    public Contenido createContenido() {
        return new Contenido();
    }

    /**
     * Create an instance of {@link DetalleDocumento }
     * 
     */
    public DetalleDocumento createDetalleDocumento() {
        return new DetalleDocumento();
    }

    /**
     * Create an instance of {@link Anexos }
     * 
     */
    public Anexos createAnexos() {
        return new Anexos();
    }

    /**
     * Create an instance of {@link AnexosUrl }
     * 
     */
    public AnexosUrl createAnexosUrl() {
        return new AnexosUrl();
    }

    /**
     * Create an instance of {@link AnexosReferencia }
     * 
     */
    public AnexosReferencia createAnexosReferencia() {
        return new AnexosReferencia();
    }

    /**
     * Create an instance of {@link AnexoUrl }
     * 
     */
    public AnexoUrl createAnexoUrl() {
        return new AnexoUrl();
    }

    /**
     * Create an instance of {@link AnexoReferencia }
     * 
     */
    public AnexoReferencia createAnexoReferencia() {
        return new AnexoReferencia();
    }

    /**
     * Create an instance of {@link DetalleAnexo }
     * 
     */
    public DetalleAnexo createDetalleAnexo() {
        return new DetalleAnexo();
    }

    /**
     * Create an instance of {@link HashDocumento }
     * 
     */
    public HashDocumento createHashDocumento() {
        return new HashDocumento();
    }

    /**
     * Create an instance of {@link SIA }
     * 
     */
    public SIA createSIA() {
        return new SIA();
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
     * Create an instance of {@link JAXBElement }{@code <}{@link RespuestaPeticionAcceso }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link RespuestaPeticionAcceso }{@code >}
     */
    @XmlElementDecl(namespace = "http://administracion.gob.es/punto-unico-notificaciones/respuestaPeticionAcceso", name = "RespuestaPeticionAcceso")
    public JAXBElement<RespuestaPeticionAcceso> createRespuestaPeticionAcceso(RespuestaPeticionAcceso value) {
        return new JAXBElement<RespuestaPeticionAcceso>(_RespuestaPeticionAcceso_QNAME, RespuestaPeticionAcceso.class, null, value);
    }

}
