
package com.imatia.cividas.registro.lema.wsdl.localizarealizadas;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para Estado.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * <p>
 * <pre>
 * &lt;simpleType name="Estado"&gt;
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&gt;
 *     &lt;enumeration value="ACEPTADA"/&gt;
 *     &lt;enumeration value="RECHAZADA"/&gt;
 *     &lt;enumeration value="EXPIRADA"/&gt;
 *     &lt;enumeration value="REALIZADA_TEU"/&gt;
 *     &lt;enumeration value="LEIDA"/&gt;
 *   &lt;/restriction&gt;
 * &lt;/simpleType&gt;
 * </pre>
 * 
 */
@XmlType(name = "Estado")
@XmlEnum
public enum Estado {

    ACEPTADA,
    RECHAZADA,
    EXPIRADA,
    REALIZADA_TEU,
    LEIDA;

    public String value() {
        return name();
    }

    public static Estado fromValue(String v) {
        return valueOf(v);
    }

}
