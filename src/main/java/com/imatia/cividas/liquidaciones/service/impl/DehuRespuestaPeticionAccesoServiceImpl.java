package com.imatia.cividas.liquidaciones.service.impl;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.imatia.cividas.liquidaciones.mapper.DehuDetalleDocumentoMapper;
import com.imatia.cividas.liquidaciones.mapper.DehuRespuestaPeticionAccesoMapper;
import com.imatia.cividas.liquidaciones.model.DehuDetalleDocumento;
import com.imatia.cividas.liquidaciones.model.DehuDocumentoAcuse;
import com.imatia.cividas.liquidaciones.model.DehuRespuestaLocaliza;
import com.imatia.cividas.liquidaciones.model.DehuRespuestaPeticionAcceso;
import com.imatia.cividas.liquidaciones.model.DehuRespuestaPeticionAcceso.TipoRespuestaPeticionAcceso;
import com.imatia.cividas.liquidaciones.model.NotificationExtraData;
import com.imatia.cividas.liquidaciones.repository.DehuRespuestaPeticionAccesoRepository;
import com.imatia.cividas.liquidaciones.service.DehuDetalleDocumentoService;
import com.imatia.cividas.liquidaciones.service.DehuDocumentoAcuseService;
import com.imatia.cividas.liquidaciones.service.DehuRespuestaPeticionAccesoService;
import com.imatia.cividas.liquidaciones.service.utils.ReplaceUtils;
import com.imatia.cividas.registro.lema.common.response.ResponseDehuData;
import com.imatia.cividas.registro.lema.wsdl.consultarealizadas.ConsultaRealizadas;
import com.imatia.cividas.registro.lema.wsdl.consultarealizadas.RespuestaConsultaRealizadas;
import com.imatia.cividas.registro.lema.wsdl.peticionacceso.PeticionAcceso;
import com.imatia.cividas.registro.lema.wsdl.respuestapeticionacceso.RespuestaPeticionAcceso;

@Service
public class DehuRespuestaPeticionAccesoServiceImpl implements DehuRespuestaPeticionAccesoService {

	private final DehuRespuestaPeticionAccesoRepository repository;
	private final DehuDetalleDocumentoService dehuDetalleDocumentoService;

	private final DehuDocumentoAcuseService dehuDocumentoAcuseService;

	@Autowired
	public DehuRespuestaPeticionAccesoServiceImpl(DehuRespuestaPeticionAccesoRepository repository,
			DehuDetalleDocumentoService dehuDetalleDocumentoService,
			DehuDocumentoAcuseService dehuDocumentoAcuseService) {
		this.repository = repository;
		this.dehuDetalleDocumentoService = dehuDetalleDocumentoService;
		this.dehuDocumentoAcuseService = dehuDocumentoAcuseService;
	}

	@Override
	public DehuRespuestaPeticionAcceso create(ResponseDehuData<RespuestaPeticionAcceso> peticionAcceso,
			DehuRespuestaPeticionAcceso dehuRespuestaPeticionAcceso, DehuRespuestaLocaliza dehuRespuestaLocaliza,
			NotificationExtraData notificationExtraData) throws IOException {

		DehuRespuestaPeticionAccesoMapper.mapToSimpleDehuRespuestaPeticionAcceso(dehuRespuestaPeticionAcceso,
				peticionAcceso);
		dehuRespuestaPeticionAcceso.setDehuRespuestaLocalizaId(dehuRespuestaLocaliza);

		DehuDetalleDocumento dehuDetalleDocumento = DehuDetalleDocumentoMapper
				.mapToSimpleDehuDetalleDocumento(peticionAcceso.getSpecificStateData().getDocumento());
		dehuDetalleDocumento.setDehuRespuestaPeticionAcceso(dehuRespuestaPeticionAcceso);

		dehuDetalleDocumentoService.manageDocument(dehuDetalleDocumento,
				peticionAcceso.getSpecificStateData().getDocumento(), dehuRespuestaPeticionAcceso,
				notificationExtraData);
		dehuRespuestaPeticionAcceso.setDocumento(dehuDetalleDocumento);

		byte[] pdfAcuse = dehuDocumentoAcuseService.getAcuseDocument(peticionAcceso.getSpecificStateData().getOpcionesRespuestaPeticionAcceso(), dehuRespuestaPeticionAcceso);

		if(pdfAcuse != null) {
			
			DehuDocumentoAcuse dehuDocumentoAcuse = dehuDocumentoAcuseService.create(pdfAcuse,
					dehuRespuestaPeticionAcceso, notificationExtraData);

			dehuRespuestaPeticionAcceso.setDehuDocumentoAcuse(dehuDocumentoAcuse);	
		}
		
		dehuRespuestaPeticionAcceso.setAnexos(new HashSet<>());
		dehuRespuestaPeticionAcceso.setTipo(TipoRespuestaPeticionAcceso.peticionAcceso.toString());
		
		return repository.save(dehuRespuestaPeticionAcceso);
	}

	@Override
	public DehuRespuestaPeticionAcceso createRealizadas(ResponseDehuData<RespuestaConsultaRealizadas> consultaRealizadas,
			DehuRespuestaPeticionAcceso dehuRespuestaPeticionAcceso, DehuRespuestaLocaliza dehuRespuestaLocaliza,
			NotificationExtraData notificationExtraData) throws IOException {

		DehuRespuestaPeticionAccesoMapper.mapToSimpleDehuRespuestaPeticionAcceso(dehuRespuestaPeticionAcceso,
				consultaRealizadas);
		dehuRespuestaPeticionAcceso.setDehuRespuestaLocalizaId(dehuRespuestaLocaliza);

		DehuDetalleDocumento dehuDetalleDocumento = DehuDetalleDocumentoMapper
				.mapRealizadasToSimpleDehuDetalleDocumento(consultaRealizadas.getSpecificStateData().getDocumento());
		dehuDetalleDocumento.setDehuRespuestaPeticionAcceso(dehuRespuestaPeticionAcceso);

		dehuDetalleDocumentoService.manageDocumentRealizadas(dehuDetalleDocumento,
				consultaRealizadas.getSpecificStateData().getDocumento(), dehuRespuestaPeticionAcceso,
				notificationExtraData);
		dehuRespuestaPeticionAcceso.setDocumento(dehuDetalleDocumento);

		byte[] pdfAcuse = dehuDocumentoAcuseService.getAcuseDocumentRealizadas(consultaRealizadas.getSpecificStateData().getOpcionesRespuestaConsultaRealizadas(), dehuRespuestaPeticionAcceso);

		if(pdfAcuse != null) {
			
			DehuDocumentoAcuse dehuDocumentoAcuse = dehuDocumentoAcuseService.create(pdfAcuse,
					dehuRespuestaPeticionAcceso, notificationExtraData);

			dehuRespuestaPeticionAcceso.setDehuDocumentoAcuse(dehuDocumentoAcuse);	
		}
		
		dehuRespuestaPeticionAcceso.setAnexos(new HashSet<>());
		dehuRespuestaPeticionAcceso.setTipo(TipoRespuestaPeticionAcceso.consultaRealizadas.toString());
		
		return repository.save(dehuRespuestaPeticionAcceso);
	}

	@Override
	@Transactional(propagation = Propagation.REQUIRES_NEW)
	public void createErrorCase(ResponseDehuData<RespuestaPeticionAcceso> respuestaPeticionAcceso,
			DehuRespuestaPeticionAcceso dehuRespuestaPeticionAcceso, DehuRespuestaLocaliza dehuRespuestaLocaliza,
			PeticionAcceso peticionAcceso) {
		DehuRespuestaPeticionAccesoMapper.mapToErrorDehuRespuestaPeticionAcceso(dehuRespuestaPeticionAcceso,
				respuestaPeticionAcceso);
		dehuRespuestaPeticionAcceso.setDehuRespuestaLocalizaId(dehuRespuestaLocaliza);
		dehuRespuestaPeticionAcceso.setIdentificador(peticionAcceso.getIdentificador());
		dehuRespuestaPeticionAcceso.setFechaEvento(LocalDateTime.now());
		dehuRespuestaPeticionAcceso.setTipo(TipoRespuestaPeticionAcceso.peticionAcceso.toString());
		dehuRespuestaPeticionAcceso.setCodigoOrigen(peticionAcceso.getCodigoOrigen());
		dehuRespuestaPeticionAcceso.setConcepto(ReplaceUtils.normalizarComillas(peticionAcceso.getConcepto()));

		repository.save(dehuRespuestaPeticionAcceso);
	}

	@Override
	public boolean existsRespuestaPeticionAccesoOk(String identificador) {
		
		return repository.existsByIdentificadorAndCode(identificador, 200);
	}

	@Override
	@Transactional(propagation = Propagation.REQUIRES_NEW)
	public void createErrorCaseRealizadas(ResponseDehuData<RespuestaConsultaRealizadas> respuestaConsultaRealizadas,
			DehuRespuestaPeticionAcceso dehuRespuestaPeticionAcceso, DehuRespuestaLocaliza dehuRespuestaLocaliza,
			ConsultaRealizadas consultaRealizadas) {

		DehuRespuestaPeticionAccesoMapper.mapToErrorDehuRespuestaPeticionAcceso(dehuRespuestaPeticionAcceso,
				respuestaConsultaRealizadas);
		dehuRespuestaPeticionAcceso.setDehuRespuestaLocalizaId(dehuRespuestaLocaliza);
		dehuRespuestaPeticionAcceso.setIdentificador(consultaRealizadas.getIdentificador());
		dehuRespuestaPeticionAcceso.setFechaEvento(LocalDateTime.now());
		dehuRespuestaPeticionAcceso.setTipo(TipoRespuestaPeticionAcceso.consultaRealizadas.toString());
		dehuRespuestaPeticionAcceso.setCodigoOrigen(consultaRealizadas.getCodigoOrigen());
		dehuRespuestaPeticionAcceso.setConcepto(ReplaceUtils.normalizarComillas(consultaRealizadas.getConcepto()));

		repository.save(dehuRespuestaPeticionAcceso);
		
	}

	@Override
	public DehuRespuestaPeticionAcceso findFirstByIdentificadorAndTipoOrderByFechaEventoDesc(String identificador, String tipo) {
		
		Optional<DehuRespuestaPeticionAcceso> optional = repository.findFirstByIdentificadorAndTipoOrderByFechaEventoDesc(identificador, tipo);
		return optional.isPresent()?optional.get():null;	
	}
	
	@Override
	public void updateNumDocXem(String id, Integer numDocXemNuevo) {

		repository.updateNumDocXemByIdentificador(id, numDocXemNuevo);
	}
	
}