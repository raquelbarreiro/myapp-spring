
package com.imatia.cividas.registro.lema.wsdl.consultaacusepdf;

import java.math.BigInteger;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para ConsultaAcusePdf complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="ConsultaAcusePdf"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="nifReceptor" type="{http://administracion.gob.es/punto-unico-notificaciones/consultaAcusePdf}Nif"/&gt;
 *         &lt;element name="identificador" type="{http://administracion.gob.es/punto-unico-notificaciones/consultaAcusePdf}Identificador"/&gt;
 *         &lt;element name="codigoOrigen" type="{http://www.w3.org/2001/XMLSchema}integer"/&gt;
 *         &lt;element name="identificadorAcusePdf" type="{http://administracion.gob.es/punto-unico-notificaciones/consultaAcusePdf}IdentificadorAcusePdf"/&gt;
 *         &lt;element name="opcionesConsultaAcusePdf" type="{http://administracion.gob.es/punto-unico-notificaciones/consultaAcusePdf}Opciones" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ConsultaAcusePdf", propOrder = {
    "nifReceptor",
    "identificador",
    "codigoOrigen",
    "identificadorAcusePdf",
    "opcionesConsultaAcusePdf"
})
@XmlRootElement(name = "ConsultaAcusePdf")
public class ConsultaAcusePdf {

    @XmlElement(required = true)
    protected String nifReceptor;
    @XmlElement(required = true)
    protected String identificador;
    @XmlElement(required = true)
    protected BigInteger codigoOrigen;
    @XmlElement(required = true)
    protected IdentificadorAcusePdf identificadorAcusePdf;
    protected Opciones opcionesConsultaAcusePdf;

    /**
     * Obtiene el valor de la propiedad nifReceptor.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNifReceptor() {
        return nifReceptor;
    }

    /**
     * Define el valor de la propiedad nifReceptor.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNifReceptor(String value) {
        this.nifReceptor = value;
    }

    /**
     * Obtiene el valor de la propiedad identificador.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIdentificador() {
        return identificador;
    }

    /**
     * Define el valor de la propiedad identificador.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIdentificador(String value) {
        this.identificador = value;
    }

    /**
     * Obtiene el valor de la propiedad codigoOrigen.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getCodigoOrigen() {
        return codigoOrigen;
    }

    /**
     * Define el valor de la propiedad codigoOrigen.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setCodigoOrigen(BigInteger value) {
        this.codigoOrigen = value;
    }

    /**
     * Obtiene el valor de la propiedad identificadorAcusePdf.
     * 
     * @return
     *     possible object is
     *     {@link IdentificadorAcusePdf }
     *     
     */
    public IdentificadorAcusePdf getIdentificadorAcusePdf() {
        return identificadorAcusePdf;
    }

    /**
     * Define el valor de la propiedad identificadorAcusePdf.
     * 
     * @param value
     *     allowed object is
     *     {@link IdentificadorAcusePdf }
     *     
     */
    public void setIdentificadorAcusePdf(IdentificadorAcusePdf value) {
        this.identificadorAcusePdf = value;
    }

    /**
     * Obtiene el valor de la propiedad opcionesConsultaAcusePdf.
     * 
     * @return
     *     possible object is
     *     {@link Opciones }
     *     
     */
    public Opciones getOpcionesConsultaAcusePdf() {
        return opcionesConsultaAcusePdf;
    }

    /**
     * Define el valor de la propiedad opcionesConsultaAcusePdf.
     * 
     * @param value
     *     allowed object is
     *     {@link Opciones }
     *     
     */
    public void setOpcionesConsultaAcusePdf(Opciones value) {
        this.opcionesConsultaAcusePdf = value;
    }

}
