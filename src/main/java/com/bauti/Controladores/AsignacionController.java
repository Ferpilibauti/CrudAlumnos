package com.bauti.Controladores;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bauti.Entidades.AsignacionDocente;
import com.bauti.Entidades.Vistas;
import com.bauti.Servicios.AsignacionService;
import com.bauti.utilities.ApiRespuesta;
import com.fasterxml.jackson.annotation.JsonView;

@RestController
@RequestMapping("api/v1/asignaciones")
public class AsignacionController {
	
	private AsignacionService servicio;
	
	public AsignacionController(AsignacionService servicio) {
		this.servicio = servicio;
	}

	@JsonView(Vistas.ProfesorDetalle.class)
	@GetMapping("/profesores/{idProfesor}")
	public ResponseEntity<?> obtenerAsignacionesPorDocente(@PathVariable Integer idProfesor){
		Iterable<AsignacionDocente> asignaciones = servicio.obtenerAsignacionesPorDocente(idProfesor);
		if(!asignaciones.iterator().hasNext()) {
			return new ResponseEntity<>(ApiRespuesta.error("No tiene asignaciones", null), HttpStatus.NO_CONTENT);
		}
		return new ResponseEntity<ApiRespuesta<Iterable<AsignacionDocente>>>(ApiRespuesta.success("Asignaciones Recuperadas", asignaciones, null), HttpStatus.OK);
	}
	
	@GetMapping("/comisiones/{idComision}")
	@JsonView(Vistas.ComisionDetalle.class)
	public ResponseEntity<?> obtenerAsignacionesPorComision(@PathVariable Integer idComision){
		Iterable<AsignacionDocente> asignaciones = servicio.obtenerAsignacionesPorComision(idComision);
		if(!asignaciones.iterator().hasNext()) {
			return new ResponseEntity<>(ApiRespuesta.error("No se encontraron asignaciones", null), HttpStatus.NO_CONTENT);
		}
		return new ResponseEntity<ApiRespuesta<Iterable<AsignacionDocente>>>(ApiRespuesta.success("Asignaciones recuperadas", asignaciones, null), HttpStatus.OK);
	}
	
	@GetMapping
	@JsonView(Vistas.Basico.class)
	public ResponseEntity<?> obtenerAsignacionPorId(@PathVariable Integer id){
		try {
			AsignacionDocente asignacion = servicio.obtenerAsignacionPorId(id);
			return new ResponseEntity<ApiRespuesta<AsignacionDocente>>(ApiRespuesta.success("Asignacion encontrada", asignacion, null), HttpStatus.OK);
		}	catch(RuntimeException e) {
			return new ResponseEntity<ApiRespuesta<String>>(ApiRespuesta.error(e.getMessage(), null),HttpStatus.NOT_FOUND);
		}
	}
	
	@DeleteMapping
	@JsonView(Vistas.Basico.class)
	public ResponseEntity<?> eliminarAsignacion(@PathVariable Integer id){
		try {
			AsignacionDocente borrado = servicio.borrarAsignacion(id);
			return new ResponseEntity<ApiRespuesta<AsignacionDocente>>(ApiRespuesta.success("Asignacion borrada", borrado, null), HttpStatus.NO_CONTENT);
		} catch (RuntimeException e){
			return new ResponseEntity<ApiRespuesta<String>>(ApiRespuesta.error(e.getMessage(), null),HttpStatus.NOT_FOUND);
		}
	}
	
	@PostMapping
	@JsonView(Vistas.Basico.class)
	public ResponseEntity<?> registrarAsignacion(@RequestBody AsignacionRequest request){
		try {
			AsignacionDocente nuevo = servicio.registrarAsignacion(request.getIdProf(), request.getIdCom(), request.getCargo());
			return new ResponseEntity<ApiRespuesta<AsignacionDocente>>(ApiRespuesta.success("Asignacion registrada", nuevo, null), HttpStatus.CREATED);
		} catch (RuntimeException e){
			return new ResponseEntity<ApiRespuesta<String>>(ApiRespuesta.error(e.getMessage(), null),HttpStatus.BAD_REQUEST);
		}
	}
	
	public static class AsignacionRequest{
		private Integer idProf;
		private Integer idCom;
		private String cargo;
		public Integer getIdProf() {
			return idProf;
		}
		public void setIdProf(Integer idProf) {
			this.idProf = idProf;
		}
		public Integer getIdCom() {
			return idCom;
		}
		public void setIdCom(Integer idCom) {
			this.idCom = idCom;
		}
		public String getCargo() {
			return cargo;
		}
		public void setCargo(String cargo) {
			this.cargo = cargo;
		}
		
	}
}
