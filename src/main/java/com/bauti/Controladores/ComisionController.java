package com.bauti.Controladores;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bauti.Entidades.Comision;
import com.bauti.Entidades.Vistas;
import com.bauti.Servicios.ComisionService;
import com.bauti.utilities.ApiRespuesta;
import com.fasterxml.jackson.annotation.JsonView;

@RestController
@RequestMapping("api/v1/comisiones")
public class ComisionController {

	private ComisionService servicioComision;
	
	public ComisionController(ComisionService servicioComision) {
		this.servicioComision = servicioComision;
	}



	@JsonView(Vistas.ComisionDetalle.class)
	@GetMapping("{idMateria}/materia")
	public ResponseEntity<ApiRespuesta<List<Comision>>> obtenerComisionesMateria(@PathVariable Integer idMateria,
			@PageableDefault(page = 0, size = 10, sort = "id") Pageable pageable){
		Page<Comision> comisiones = servicioComision.obtenerComisionesMateria(idMateria, pageable);
		return new ResponseEntity<ApiRespuesta<List<Comision>>>(ApiRespuesta.success("Comisiones recuperadas", comisiones.getContent(), comisiones),HttpStatus.OK);
	}
	
	@JsonView(Vistas.ComisionDetalle.class)
	@GetMapping
	public ResponseEntity<ApiRespuesta<Comision>> obtenerComisionMateria(@RequestBody ComGetRequest comision){
		try {
			Comision obtenida = servicioComision.obtenerComisionMateria(comision.getIdComision(), comision.getIdMateria());
			return new ResponseEntity<ApiRespuesta<Comision>>(ApiRespuesta.success("Comision recuperada", obtenida, null) ,HttpStatus.OK);
		} catch (RuntimeException e) {
			return new ResponseEntity<ApiRespuesta<Comision>>(ApiRespuesta.error(e.getMessage(), null), HttpStatus.NOT_FOUND);
		}
	}
	
	@JsonView(Vistas.Basico.class)
	@PostMapping
	public ResponseEntity<?> registrarComision(@RequestBody ComPostRequest nueva){
		try {
			Comision comision =servicioComision.registrarComision(nueva.getIdMateria(),
					nueva.getCicloLectivo(),
					nueva.getCodigoHorarioComision());
			ResponseEntity.created(null).body(ApiRespuesta.success("Se creo la comision", comision, null));
			} catch(IllegalArgumentException ie) {
				return ResponseEntity.badRequest().body(ApiRespuesta.error(ie.getMessage(), null));
			}
			catch(RuntimeException e) {
				return new ResponseEntity<Object>(ApiRespuesta.error(e.getMessage(), null), HttpStatus.CONFLICT);
			}
		// no llega nunca
		return null;
	}
	
	@JsonView(Vistas.Basico.class)
	public ResponseEntity<?> borrarComision(@PathVariable Integer id){
		try {
			return new ResponseEntity<ApiRespuesta<Comision>>(ApiRespuesta.success("Comision borrada", null, null), HttpStatus.NO_CONTENT);
		} catch (RuntimeException e) {
			return new ResponseEntity<ApiRespuesta<String>>(ApiRespuesta.error(e.getMessage(), null), HttpStatus.NOT_FOUND);
		}
	}
	
	
	
	
	public static class ComGetRequest{
		private Integer idMateria;
		private Integer idComision;
		public Integer getIdMateria() {
			return idMateria;
		}
		public void setIdMateria(Integer idMateria) {
			this.idMateria = idMateria;
		}
		public Integer getIdComision() {
			return idComision;
		}
		public void setIdComision(Integer idComision) {
			this.idComision = idComision;
		}
	}
	public static class ComPostRequest{
		private String cicloLectivo;
		private Integer codigoHorarioComision;
		private Integer idMateria;
		
		public String getCicloLectivo() {
			return cicloLectivo;
		}
		public void setCicloLectivo(String cicloLectivo) {
			this.cicloLectivo = cicloLectivo;
		}
		public Integer getCodigoHorarioComision() {
			return codigoHorarioComision;
		}
		public void setCodigoHorarioComision(Integer codigoHorarioComision) {
			this.codigoHorarioComision = codigoHorarioComision;
		}
		public Integer getIdMateria() {
			return idMateria;
		}
		public void setIdMateria(Integer idMateria) {
			this.idMateria = idMateria;
		}
	}
}




