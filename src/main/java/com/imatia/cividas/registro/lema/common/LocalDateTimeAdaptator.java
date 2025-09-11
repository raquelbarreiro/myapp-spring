package com.imatia.cividas.registro.lema.common;

import java.time.LocalDateTime;

import javax.xml.bind.annotation.adapters.XmlAdapter;
import javax.xml.datatype.DatatypeConstants;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;

public class LocalDateTimeAdaptator extends XmlAdapter<XMLGregorianCalendar, LocalDateTime> {
	
	public LocalDateTime unmarshal(XMLGregorianCalendar val) throws Exception {
		return val.toGregorianCalendar().toZonedDateTime().toLocalDateTime();
	}

	public XMLGregorianCalendar marshal(LocalDateTime val) throws Exception {

		return DatatypeFactory.newInstance().newXMLGregorianCalendar(val.getYear(), val.getMonthValue(),
				val.getDayOfMonth(), val.getHour(), val.getMinute(), val.getSecond(), DatatypeConstants.FIELD_UNDEFINED,
				DatatypeConstants.FIELD_UNDEFINED);
	}
}
