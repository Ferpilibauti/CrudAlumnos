package com.bauti.Controladores;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bauti.Entidades.Inscripcion;
import com.bauti.Entidades.Vistas;
import com.bauti.Servicios.InscripcionService;
import com.bauti.utilities.ApiRespuesta;
import com.fasterxml.jackson.annotation.JsonView;

@RestController
@RequestMapping("api/v1/inscripciones")
public class InscripcionController {

	private InscripcionService servicio;

	public InscripcionController(InscripcionService servicio) {
		this.servicio = servicio;
	}
	
	@PostMapping
	@JsonView(Vistas.Basico.class)
	public ResponseEntity<?> registrarInscripcion(@RequestBody InscripcionRequest request){
		try {
			Inscripcion nuevaInscripcion = servicio.registrarInscripcion(request.getIdAlumno(), request.getIdComision());
			return ResponseEntity.status(HttpStatus.CREATED).body(ApiRespuesta.success("Inscripcion registrada", nuevaInscripcion, null));
		} catch (RuntimeException e) {
			return ResponseEntity.badRequest().body(ApiRespuesta.error(e.getMessage(), null));
		}
	}
	
	@GetMapping("/{idAlumno}/alumno")
	@JsonView(Vistas.AlumnoDetalle.class)
	public ResponseEntity<ApiRespuesta<Iterable<Inscripcion>>> obtenerInscripcionesPorIdAlumno(@PathVariable Integer idAlumno,
				@PageableDefault(page = 0, size = 10, sort = "id") Pageable pageable){
		Page<Inscripcion> inscripciones = servicio.obtenerInscripcionesPorIdAlumno(idAlumno, pageable);
		return new ResponseEntity<ApiRespuesta<Iterable<Inscripcion>>>(ApiRespuesta.success("Inscripciones recuperadas", inscripciones.getContent(), inscripciones), HttpStatus.OK);
	}
	
	@GetMapping("/{idMateria}/materia")
	@JsonView(Vistas.ComisionDetalle.class)
	public ResponseEntity<ApiRespuesta<Iterable<Inscripcion>>> obtenerInscripcionesPorIdMateria(@PathVariable Integer idMateria,
			@PageableDefault(page = 0, size = 10, sort = "id") Pageable pageable){
		Page<Inscripcion> inscripciones = servicio.obtenerInscripcionesPorIdMateria(idMateria, pageable);
		return new ResponseEntity<ApiRespuesta<Iterable<Inscripcion>>>(ApiRespuesta.success("Inscripciones recuperadas", inscripciones.getContent(), inscripciones), HttpStatus.OK);
	}
	
	@DeleteMapping("/{id}")
	@JsonView(Vistas.Basico.class)
	public ResponseEntity<?> anularInscripcion(@PathVariable Integer idInscripcion) {
		try {
			Inscripcion borrable = servicio.anularInscripcion(idInscripcion);
			return new ResponseEntity<ApiRespuesta<Inscripcion>>(ApiRespuesta.success("Se borro exitosamente", borrable, null), HttpStatus.OK);
		} catch(RuntimeException e) {
			return ResponseEntity.badRequest().body(ApiRespuesta.error(e.getMessage(), null));
		}
	}

	
	public static class InscripcionRequest {
        private Integer idAlumno;
        private Integer idComision;

        public Integer getIdAlumno() { return idAlumno; }
        public void setIdAlumno(Integer idAlumno) { this.idAlumno = idAlumno; }

        public Integer getIdComision() { return idComision; }
        public void setIdComision(Integer idComision) { this.idComision = idComision; }
    }
}
