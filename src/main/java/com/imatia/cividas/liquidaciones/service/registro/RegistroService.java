package com.imatia.cividas.liquidaciones.service.registro;

import java.net.MalformedURLException;
import java.util.HashSet;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.imatia.cividas.liquidaciones.model.DehuRespuestaPeticionAcceso;
import com.imatia.cividas.liquidaciones.model.NotificationExtraData;
import com.imatia.cividas.liquidaciones.model.exceptions.CannotCreateAsientoException;
import com.imatia.cividas.liquidaciones.service.utils.PropertiesUtils;
import com.imatia.cividas.liquidaciones.service.utils.XemService;
import com.imatia.cividas.registro.common.model.registro.sir.catalog.enums.TipoDocumentoEnum;
import com.imatia.cividas.registro.common.model.registro.sir.catalog.enums.TipoIdentificadorEnum;
import com.imatia.cividas.registro.common.model.registro.sir.catalog.enums.TipoRegistroEnum;
import com.imatia.cividas.registro.common.model.registro.sir.catalog.enums.ValidezDocumentoEnum;
import com.imatia.cividas.registro.common.model.request.CreateAnexoAlfrescoRequest;
import com.imatia.cividas.registro.common.model.request.CreateAsientoRequest;
import com.imatia.cividas.registro.common.model.request.CreateInteresadoRequest;
import com.imatia.cividas.registro.common.model.response.RegAsientoResponse;
import com.imatia.cividas.registro.rest.interfaces.IAuthRestClient;
import com.imatia.cividas.registro.rest.interfaces.IRegistroRestClient;
import com.imatia.cividas.registro.rest.response.RegistroRESTResponse;
import com.imatia.cividas.registro.rest.response.RegistroRESTResponse.Code;

@Service
public class RegistroService {

    private static final Logger LOGGER = LoggerFactory.getLogger(RegistroService.class);

    @Value("${registro.api.auth.authorization}")
    private String authorization;
    @Value("${registro.api.auth.grantType}")
    private String grantType;
    @Value("${registro.api.auth.user}")
    private String user;
    @Value("${registro.api.auth.password}")
    private String password;

    private IAuthRestClient iAuthRestClient;
    private IRegistroRestClient iRegistroRestClient;
    private PropertiesUtils propertiesUtil;
    private XemService xemService;

    @Autowired
    public RegistroService(IAuthRestClient iAuthRestClient, IRegistroRestClient iRegistroRestClient, PropertiesUtils propertiesUtil, XemService xemService) {
        this.iAuthRestClient = iAuthRestClient;
        this.iRegistroRestClient = iRegistroRestClient;
        this.propertiesUtil = propertiesUtil;
        this.xemService = xemService;
    }


    public Map<String, String> getRegistroToken() {
        return iAuthRestClient.login(authorization, grantType, user, password);
    }

    public RegAsientoResponse createAsientoEntrada(DehuRespuestaPeticionAcceso dehuRespuestaPeticionAcceso, NotificationExtraData notificationExtraData) throws MalformedURLException {
        String token = getRegistroToken().get("access_token");
        RegistroRESTResponse<RegAsientoResponse> asientoEntrada;
        try {
            asientoEntrada = iRegistroRestClient.createAsientoEntrada(token, createAsientoEntradaRequest(dehuRespuestaPeticionAcceso, notificationExtraData));

            if (asientoEntrada == null) {
                throw new CannotCreateAsientoException("No se ha creado correctamente el asiento de entrada");
            }
            
            if(Code.KO.equals(asientoEntrada.getResponseCode())) {
            	throw new CannotCreateAsientoException("Ha fallado el servicio de creación del asiento de entrada, el mensaje de error es: " + asientoEntrada.getResponseMessage());	
            }
            
            if(Code.WARNING.equals(asientoEntrada.getResponseCode())) {
            	LOGGER.warn(String.format("Se ha producido una advertencia al crear el asiento de entrada, el mensaje es: %s", asientoEntrada.getResponseMessage()));	
            }
            
            asientoEntrada.getData().getAnexos().forEach(regAnexoResponse -> {
                if (regAnexoResponse.getEsJustificante()) {
                    xemService.createXemTramitAndXemTxtByFile(regAnexoResponse.getDsNombreOriginal(), regAnexoResponse.getRegIdAlfresco(), notificationExtraData, "XRX", regAnexoResponse.getIdDocFirmado());
                    notificationExtraData.incrementCurrentTramitNumber();
                }
            });
            xemService.createXemTramitByRegister(notificationExtraData);
            notificationExtraData.incrementCurrentTramitNumber();
            return asientoEntrada.getData();
        } catch (Exception e) {
            LOGGER.error("Error inesperado al crear el Asiento Entrada.", e);
        }
        return null;
    }

    public CreateAsientoRequest createAsientoEntradaRequest(DehuRespuestaPeticionAcceso dehuRespuestaPeticionAcceso, NotificationExtraData notificationExtraData) {
        CreateAsientoRequest createAsientoRequest = new CreateAsientoRequest();

        createAsientoRequest.setFeEntrada(notificationExtraData.getCurrentDate());
        createAsientoRequest.setUserCreation(user);
		createAsientoRequest.setDsResumen(StringUtils.defaultIfEmpty(dehuRespuestaPeticionAcceso.getDescripcion(),
				StringUtils.defaultIfEmpty(dehuRespuestaPeticionAcceso.getConcepto(), " - ")));
        createAsientoRequest.setTipoRegistro(TipoRegistroEnum.ENTRADA);
        createAsientoRequest.setCodOficina(propertiesUtil.getProperty("registro.api.codigoOficina"));
        createAsientoRequest.setDsEnRgOrigen(propertiesUtil.getProperty("registro.api.descripcionOficina"));
        createAsientoRequest.setDsEnRgInicio(propertiesUtil.getProperty("registro.api.descripcionOficina"));
        createAsientoRequest.setCdEnRgInicio(propertiesUtil.getProperty("registro.api.codigoOficina"));
        createAsientoRequest.setCdUnTrOrigen(propertiesUtil.getProperty("registro.api.codigoUnidadTramitadora"));
        createAsientoRequest.setDsUnTrOrigen(propertiesUtil.getProperty("registro.api.descripcionUnidadTramitadora"));
        createAsientoRequest.setIdDocumento(notificationExtraData.getCurrentDocum().toString());

        CreateInteresadoRequest interesado = new CreateInteresadoRequest();
        interesado.setDocIndentif(Optional.ofNullable(dehuRespuestaPeticionAcceso.getNifOrganismoEmisor())
                .orElse(dehuRespuestaPeticionAcceso.getCodigoOrganismoEmisor()));
        interesado.setTipoDeDocumento(Optional.ofNullable(dehuRespuestaPeticionAcceso.getNifOrganismoEmisor())
                .map(nif -> TipoIdentificadorEnum.CIF)
                .orElse(TipoIdentificadorEnum.OTROS));
        interesado.setDsRazonSocial(StringUtils.substring(dehuRespuestaPeticionAcceso.getNombreOrganismoEmisor(), 0, 100));
        Set<CreateInteresadoRequest> interesadoSet = new HashSet<>();
        interesadoSet.add(interesado);
        createAsientoRequest.setInteresados(interesadoSet);

        Set<CreateAnexoAlfrescoRequest> createAnexoAlfrescoRequests = new HashSet<>();
        // TODO: Revisar, cuando sea posible, si funciona con todos los tipos de documentos (Anexos, anexos vía url, documentos vía url...)
        notificationExtraData.getIdsAlfresco().forEach(id -> {
            CreateAnexoAlfrescoRequest createAnexoAlfrescoRequest = new CreateAnexoAlfrescoRequest();
            createAnexoAlfrescoRequest.setTipoDocumento(TipoDocumentoEnum.DOCUMENTO_ADJUNTO);
            createAnexoAlfrescoRequest.setIdAlfresco(id);
            createAnexoAlfrescoRequest.setValidezDocumento(ValidezDocumentoEnum.ORIGINAL);
            createAnexoAlfrescoRequests.add(createAnexoAlfrescoRequest);
        });
        createAsientoRequest.setAnexosIdAlfresco(createAnexoAlfrescoRequests);
        return createAsientoRequest;
    }

}
