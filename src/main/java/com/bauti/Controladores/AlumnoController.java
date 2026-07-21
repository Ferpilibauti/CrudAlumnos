package com.bauti.Controladores;

import java.util.List;
import java.util.Optional;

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

import com.bauti.Entidades.Alumno;
import com.bauti.Entidades.Inscripcion;
import com.bauti.Entidades.Vistas;
import com.bauti.Servicios.AlumnoService;
import com.bauti.utilities.ApiRespuesta;
import com.fasterxml.jackson.annotation.JsonView;

@RestController
@RequestMapping("api/v1/alumnos")
public class AlumnoController{

	
	private AlumnoService servicio;
	
	public AlumnoController(AlumnoService servicio) {
		this.servicio = servicio;
	}

	@JsonView(Vistas.Basico.class)
	@GetMapping
	public ResponseEntity<ApiRespuesta<List<Alumno>>> getAlumnos(
			@PageableDefault(page = 0, size = 10, sort = "id") Pageable pageable){
		Page<Alumno> alumnos = servicio.obtenerAlumnos(pageable);

		ApiRespuesta<List<Alumno>> respuesta = ApiRespuesta.success("Usuarios recuperados", alumnos.getContent(), alumnos);
		return new ResponseEntity<ApiRespuesta<List<Alumno>>>(respuesta, HttpStatus.OK);
	}
	
	@JsonView(Vistas.AlumnoDetalle.class)
	@GetMapping("/{id}")
	public ResponseEntity<ApiRespuesta<Alumno>> getAlumnosById(@PathVariable Integer id){
		Optional<Alumno> alumno = servicio.obtenerAlumnoPorId(id);
		if(alumno.isPresent()) {
			return new ResponseEntity<ApiRespuesta<Alumno>>(ApiRespuesta.success("Alumno Encontrado",alumno.get(), null), HttpStatus.OK);
		}
		return new ResponseEntity<>(ApiRespuesta.error("No se encontro el alumno", null), HttpStatus.NOT_FOUND);
	}
	
	@JsonView(Vistas.Basico.class)
	@PostMapping
	public ResponseEntity<ApiRespuesta<Alumno>> agregarAlumno(@RequestBody AlumnoRequest request) {
		try {
			Alumno nuevo = servicio.registrarAlumno(request.getNYAp(), request.getUniversidad());
			return new ResponseEntity<ApiRespuesta<Alumno>>(ApiRespuesta.success("Alumno creado exitosamente", nuevo, null), HttpStatus.CREATED);		
		} catch(RuntimeException e) {
		return ResponseEntity.badRequest().body(ApiRespuesta.error(e.getMessage(), null));
		}
	}
	
	@JsonView(Vistas.Basico.class)
	@PatchMapping("/{id}")
	public ResponseEntity<ApiRespuesta<Alumno>> actualizarParcialAlumno(@PathVariable Integer id, 
														  @RequestBody Alumno alumno ) {
		if(!servicio.existePorIdAlumno(id)) {
			return new ResponseEntity<>(ApiRespuesta.error("Alumno no encontrado", null),HttpStatus.NOT_FOUND);
		}
		return new ResponseEntity<ApiRespuesta<Alumno>>(ApiRespuesta.success("El alumno fue actualizado", servicio.actualizacionParcialAlumno(id, alumno), null), HttpStatus.OK);
	}
	
	@JsonView(Vistas.Basico.class)
	@DeleteMapping("/{id}")
	public ResponseEntity<ApiRespuesta<Alumno>> borrarAlumno(@PathVariable Integer id) {
		servicio.borrarAlumno(id);
		return new ResponseEntity <ApiRespuesta<Alumno>>(ApiRespuesta.success("El alumno fue borrado", null, null), HttpStatus.NO_CONTENT);
	}
	
	@JsonView(Vistas.AlumnoDetalle.class)
	@GetMapping("/{id}/materias")
	public ResponseEntity<ApiRespuesta<List<Inscripcion>>> obtenerMateriasPorId(@PathVariable Integer id) {
		if(!servicio.existePorIdAlumno(id)) {
			return new ResponseEntity<ApiRespuesta<List<Inscripcion>>>(ApiRespuesta.error("No se encontro al alumno", null), HttpStatus.NOT_FOUND);
		}
		return new ResponseEntity<ApiRespuesta<List<Inscripcion>>>(ApiRespuesta.success("Se encontro la historia academica", servicio.obtenerMateriasPorId(id), null), HttpStatus.OK);
	}
	
	public static class AlumnoRequest{
		private String nYAp;
		private String universidad;
		
		public String getNYAp() {
			return nYAp;
		}
		public void setNYAp(String nYAp) {
			this.nYAp = nYAp;
		}
		public String getUniversidad() {
			return universidad;
		}
		public void setUniversidad(String universidad) {
			this.universidad = universidad;
		}
		
	}
}
