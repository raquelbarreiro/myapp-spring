
package com.imatia.cividas.registro.lema.wsdl.respuestalocaliza;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the es.gob.administracion.punto_unico_notificaciones.respuestalocaliza package. 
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

    private final static QName _RespuestaLocaliza_QNAME = new QName("http://administracion.gob.es/punto-unico-notificaciones/respuestaLocaliza", "RespuestaLocaliza");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: es.gob.administracion.punto_unico_notificaciones.respuestalocaliza
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link RespuestaLocaliza }
     * 
     */
    public RespuestaLocaliza createRespuestaLocaliza() {
        return new RespuestaLocaliza();
    }

    /**
     * Create an instance of {@link Envios }
     * 
     */
    public Envios createEnvios() {
        return new Envios();
    }

    /**
     * Create an instance of {@link Envio }
     * 
     */
    public Envio createEnvio() {
        return new Envio();
    }

    /**
     * Create an instance of {@link Organismo }
     * 
     */
    public Organismo createOrganismo() {
        return new Organismo();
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
     * Create an instance of {@link Persona }
     * 
     */
    public Persona createPersona() {
        return new Persona();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link RespuestaLocaliza }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link RespuestaLocaliza }{@code >}
     */
    @XmlElementDecl(namespace = "http://administracion.gob.es/punto-unico-notificaciones/respuestaLocaliza", name = "RespuestaLocaliza")
    public JAXBElement<RespuestaLocaliza> createRespuestaLocaliza(RespuestaLocaliza value) {
        return new JAXBElement<RespuestaLocaliza>(_RespuestaLocaliza_QNAME, RespuestaLocaliza.class, null, value);
    }

}
