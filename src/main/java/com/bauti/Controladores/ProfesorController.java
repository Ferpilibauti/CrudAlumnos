package com.bauti.Controladores;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bauti.Entidades.Profesor;
import com.bauti.Entidades.Vistas;
import com.bauti.Servicios.ProfesorService;
import com.bauti.utilities.ApiRespuesta;
import com.fasterxml.jackson.annotation.JsonView;

@RestController
@RequestMapping("api/v1/profesores")
public class ProfesorController {

	@Autowired
	private ProfesorService servicio;
	
	@JsonView(Vistas.Basico.class)
	@GetMapping
	public ResponseEntity<?> getProfesores(
			@PageableDefault(page = 0, size = 10, sort = "id") Pageable pageable){
		Page<Profesor> profesores = servicio.obtenerProfesores(pageable);
		return ResponseEntity.ok(ApiRespuesta.success("Profesores recuperados", profesores.getContent(), profesores));
	}
	
	@JsonView(Vistas.ProfesorDetalle.class)
	@GetMapping("/{id}")
	public ResponseEntity<?> getProfesor(@PathVariable Integer id){
		try {
			Profesor buscado = servicio.obtenerProfesorPorId(id);
			return ResponseEntity.ok(ApiRespuesta.success("Profesor Encontrado", buscado, null) );
		} catch (RuntimeException e) {
			return new ResponseEntity<ApiRespuesta<String>>(ApiRespuesta.error(e.getMessage(), null), HttpStatus.NOT_FOUND);
		}
	}
	
	@JsonView(Vistas.ProfesorDetalle.class)
	@PostMapping
	public ResponseEntity<?> registrarProfesor(@RequestBody RequestProfesor request){
		try {
			Profesor nuevo = servicio.registrarProfesor(request.getNYAp(), request.getLegajo());
			return new ResponseEntity<ApiRespuesta<Profesor>>(ApiRespuesta.success("Profesor Registrado", nuevo, null), HttpStatus.CREATED);
		} catch (RuntimeException e) {
			return ResponseEntity.badRequest().body(ApiRespuesta.error(e.getMessage(), null));
		}
	}
	
	@JsonView(Vistas.ProfesorDetalle.class)
	@PatchMapping
	public ResponseEntity<?> actualizarParcialProfesor(RequestProfesor request){
		return ResponseEntity.internalServerError().body("No fue hecho aun.");
	}
	
	@JsonView(Vistas.ProfesorDetalle.class)
	@DeleteMapping("/{id}")
	public ResponseEntity<?> borrarProfesor(@PathVariable Integer id){
		try {
			servicio.borrarProfesor(id);
			return new ResponseEntity<ApiRespuesta<String>>(ApiRespuesta.success("Profesor Borrado", null, null), HttpStatus.NO_CONTENT);
		} catch (RuntimeException e) {
			return new ResponseEntity<ApiRespuesta<String>>(ApiRespuesta.error(e.getMessage(), null), HttpStatus.NOT_FOUND);
		}
	}
	
	public static class RequestProfesor{
		private String legajo;
		private String nYAp;
		
		public String getNYAp() {
			return nYAp;
		}
		public void setnYAp(String NYAp) {
			this.nYAp = NYAp;
		}
		public String getLegajo() {
			return legajo;
		}
		public void setLegajo(String legajo) {
			this.legajo = legajo;
		}

		
	}
}
