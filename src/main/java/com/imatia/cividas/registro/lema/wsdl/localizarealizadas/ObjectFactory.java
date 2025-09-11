
package com.imatia.cividas.registro.lema.wsdl.localizarealizadas;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the es.gob.administracion.punto_unico_notificaciones.localizarealizadas package. 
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

    private final static QName _LocalizaRealizadas_QNAME = new QName("http://administracion.gob.es/punto-unico-notificaciones/localizaRealizadas", "LocalizaRealizadas");
    private final static QName _RespuestaLocalizaRealizadas_QNAME = new QName("http://administracion.gob.es/punto-unico-notificaciones/localizaRealizadas", "RespuestaLocalizaRealizadas");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: es.gob.administracion.punto_unico_notificaciones.localizarealizadas
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link LocalizaRealizadas }
     * 
     */
    public LocalizaRealizadas createLocalizaRealizadas() {
        return new LocalizaRealizadas();
    }

    /**
     * Create an instance of {@link RespuestaLocalizaRealizadas }
     * 
     */
    public RespuestaLocalizaRealizadas createRespuestaLocalizaRealizadas() {
        return new RespuestaLocalizaRealizadas();
    }

    /**
     * Create an instance of {@link Opcion }
     * 
     */
    public Opcion createOpcion() {
        return new Opcion();
    }

    /**
     * Create an instance of {@link Opciones }
     * 
     */
    public Opciones createOpciones() {
        return new Opciones();
    }

    /**
     * Create an instance of {@link Envios }
     * 
     */
    public Envios createEnvios() {
        return new Envios();
    }

    /**
     * Create an instance of {@link CodigoSia }
     * 
     */
    public CodigoSia createCodigoSia() {
        return new CodigoSia();
    }

    /**
     * Create an instance of {@link DescripcionSia }
     * 
     */
    public DescripcionSia createDescripcionSia() {
        return new DescripcionSia();
    }

    /**
     * Create an instance of {@link Sia }
     * 
     */
    public Sia createSia() {
        return new Sia();
    }

    /**
     * Create an instance of {@link Envio }
     * 
     */
    public Envio createEnvio() {
        return new Envio();
    }

    /**
     * Create an instance of {@link Receptor }
     * 
     */
    public Receptor createReceptor() {
        return new Receptor();
    }

    /**
     * Create an instance of {@link Organismo }
     * 
     */
    public Organismo createOrganismo() {
        return new Organismo();
    }

    /**
     * Create an instance of {@link Persona }
     * 
     */
    public Persona createPersona() {
        return new Persona();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link LocalizaRealizadas }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link LocalizaRealizadas }{@code >}
     */
    @XmlElementDecl(namespace = "http://administracion.gob.es/punto-unico-notificaciones/localizaRealizadas", name = "LocalizaRealizadas")
    public JAXBElement<LocalizaRealizadas> createLocalizaRealizadas(LocalizaRealizadas value) {
        return new JAXBElement<LocalizaRealizadas>(_LocalizaRealizadas_QNAME, LocalizaRealizadas.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link RespuestaLocalizaRealizadas }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link RespuestaLocalizaRealizadas }{@code >}
     */
    @XmlElementDecl(namespace = "http://administracion.gob.es/punto-unico-notificaciones/localizaRealizadas", name = "RespuestaLocalizaRealizadas")
    public JAXBElement<RespuestaLocalizaRealizadas> createRespuestaLocalizaRealizadas(RespuestaLocalizaRealizadas value) {
        return new JAXBElement<RespuestaLocalizaRealizadas>(_RespuestaLocalizaRealizadas_QNAME, RespuestaLocalizaRealizadas.class, null, value);
    }

}
