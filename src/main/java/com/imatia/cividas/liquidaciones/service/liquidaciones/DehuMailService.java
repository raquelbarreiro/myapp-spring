package com.imatia.cividas.liquidaciones.service.liquidaciones;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import com.imatia.cividas.liquidaciones.model.SuccessfullNotificationForEmail;
import com.imatia.cividas.liquidaciones.service.utils.TimerUtils;
import com.imatia.cividas.registro.lema.wsdl.common.TipoEnvioEnum;

@Component
public class DehuMailService {

    @Value("${spring.mail.username}")
	private String mailUserName;

    @Value("${mail.recipient}")
    private String destinationMail;

    @Value("${mail.data.subject}")
    private String subject;

    @Value("${mail.data.errorLocaliza.body}")
    private String bodyErrorLocaliza;

    @Value("${mail.data.body}")
    private String body;

    private final DehuStatsService statsService;
    
    @Autowired
    private JavaMailSender emailSender;
    
    private static final Logger LOGGER = LoggerFactory.getLogger(DehuMailService.class);

    public DehuMailService(DehuStatsService statsService) {
        this.statsService = statsService;
    }

    public void sendResumeMail(TimerUtils timerUtils) {
     sendMail(fillStatsData(body, timerUtils));
    }

    public void sendLocalizaErrorMail(TimerUtils timerUtils) {
        sendMail(fillStatsData(bodyErrorLocaliza, timerUtils));
    }

	private void sendMail(String mailText) {
		if (StringUtils.isNotBlank(mailText)) {

			MimeMessage mimeMessage = emailSender.createMimeMessage();
			MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, "utf-8");
			try {
				helper.setFrom(mailUserName);
				String[] destinationMails = destinationMail.split(";");
				helper.setTo(destinationMails);
				helper.setSubject(subject);
				helper.setText(mailText, true); // Use this or above line.
			} catch (MessagingException e) {
				throw new RuntimeException(e);
			}

			emailSender.send(helper.getMimeMessage());
			LOGGER.info("Enviado correo a '{}'", destinationMail);

		}
	}

    private String fillStatsData(String emptyBody, TimerUtils timerUtils) {
    	
    	String successfullNotificationsSection = generateHtmlSuccessSection(statsService.getSuccessNotifications(),
                "Se han procesado correctamente los siguientes elementos:");
    	
        String failedNotificationsSection = generateHtmlErrorSection(statsService.getFailedNotifications(),
                "No se han podido procesar las siguientes notificaciones:");

        String failedComunicationsSection = generateHtmlErrorSection(statsService.getFailedCommunications(),
                "No se han podido procesar las siguientes comunicaciones:");

		if (CollectionUtils.isEmpty(statsService.getSuccessNotifications())
				&& CollectionUtils.isEmpty(statsService.getFailedNotifications())
				&& CollectionUtils.isEmpty(statsService.getFailedCommunications())) {
        	
        	emptyBody = emptyBody.replace("%{successfullNotificationsSection}", "<strong>No hay notificaciones ni comunicaciones para descargar en la DEHU</strong><br/>")
            		.replace("%{failedNotificationsSection}", StringUtils.EMPTY)
                    .replace("%{failedComunicationsSection}", StringUtils.EMPTY);
        } else {
        	
        	emptyBody = emptyBody.replace("%{successfullNotificationsSection}", successfullNotificationsSection)
            		.replace("%{failedNotificationsSection}", failedNotificationsSection)
                    .replace("%{failedComunicationsSection}", failedComunicationsSection);	
        }
        
        return emptyBody
                .replace("%{executionTime}", timerUtils.getDurationAsString());
    }

    private String generateHtmlErrorSection(Map<String, String> items, String header) {
        if (items.isEmpty()) return "";

        String itemsHtml = items.entrySet().stream()
                .map(entry -> String.format("<li> <strong>%s</strong> <br> El mensaje de error es el siguiente: %s</li>",
                        entry.getKey(), entry.getValue()))
                .collect(Collectors.joining("\n"));

        return String.format("<div class=\"section\">\n<div>%s</div>\n<ul class=\"list\">%s</ul>\n</div>",
                header, itemsHtml);
    }
    
    private String generateHtmlSuccessSection(List<SuccessfullNotificationForEmail> successfullNotifications, String header) {
        if (successfullNotifications.isEmpty()) return "";

		String itemsHtml = successfullNotifications.stream().map(
				entry -> "<li>" + (TipoEnvioEnum.COMUNICACION.equals(entry.getTipoDeEnvio()) ? "Comunicación " : "Notificación ")
						+ "con identificador DEHU: " + "<strong>" + entry.getIdentificadorDehu() + "</strong>"
						+ ", se ha creado el documento: " + "<strong>" + entry.getIdentificadorXem() + "</strong></li>")
                .collect(Collectors.joining("\n"));

        return String.format("<div class=\"section\">\n<div>%s</div>\n<ul class=\"list\">%s</ul>\n</div>",
                header, itemsHtml);
    }

}
