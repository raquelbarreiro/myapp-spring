
package com.imatia.cividas.registro.lema.wsdl.consultarealizadas;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the es.gob.administracion.punto_unico_notificaciones.consultarealizadas package. 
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

    private final static QName _ConsultaRealizadas_QNAME = new QName("http://administracion.gob.es/punto-unico-notificaciones/consultaRealizadas", "ConsultaRealizadas");
    private final static QName _RespuestaConsultaRealizadas_QNAME = new QName("http://administracion.gob.es/punto-unico-notificaciones/consultaRealizadas", "RespuestaConsultaRealizadas");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: es.gob.administracion.punto_unico_notificaciones.consultarealizadas
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link ConsultaRealizadas }
     * 
     */
    public ConsultaRealizadas createConsultaRealizadas() {
        return new ConsultaRealizadas();
    }

    /**
     * Create an instance of {@link RespuestaConsultaRealizadas }
     * 
     */
    public RespuestaConsultaRealizadas createRespuestaConsultaRealizadas() {
        return new RespuestaConsultaRealizadas();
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
     * Create an instance of {@link ContenidoMtomInfo }
     * 
     */
    public ContenidoMtomInfo createContenidoMtomInfo() {
        return new ContenidoMtomInfo();
    }

    /**
     * Create an instance of {@link Contenido }
     * 
     */
    public Contenido createContenido() {
        return new Contenido();
    }

    /**
     * Create an instance of {@link Sia }
     * 
     */
    public Sia createSia() {
        return new Sia();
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
     * Create an instance of {@link JAXBElement }{@code <}{@link ConsultaRealizadas }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ConsultaRealizadas }{@code >}
     */
    @XmlElementDecl(namespace = "http://administracion.gob.es/punto-unico-notificaciones/consultaRealizadas", name = "ConsultaRealizadas")
    public JAXBElement<ConsultaRealizadas> createConsultaRealizadas(ConsultaRealizadas value) {
        return new JAXBElement<ConsultaRealizadas>(_ConsultaRealizadas_QNAME, ConsultaRealizadas.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link RespuestaConsultaRealizadas }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link RespuestaConsultaRealizadas }{@code >}
     */
    @XmlElementDecl(namespace = "http://administracion.gob.es/punto-unico-notificaciones/consultaRealizadas", name = "RespuestaConsultaRealizadas")
    public JAXBElement<RespuestaConsultaRealizadas> createRespuestaConsultaRealizadas(RespuestaConsultaRealizadas value) {
        return new JAXBElement<RespuestaConsultaRealizadas>(_RespuestaConsultaRealizadas_QNAME, RespuestaConsultaRealizadas.class, null, value);
    }

}
