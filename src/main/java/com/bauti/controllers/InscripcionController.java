package com.bauti.controllers;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import com.bauti.dtos.inscripcion.InscripcionRequestDto;
import com.bauti.dtos.inscripcion.InscripcionResponseDto;
import com.bauti.services.InscripcionService;
import com.bauti.utilities.ApiRespuesta;

@RestController
@RequestMapping("api/v1/inscripciones")
public class InscripcionController {

	private final InscripcionService servicio;

	public InscripcionController(InscripcionService servicio) {
		this.servicio = servicio;
	}
	
	@PostMapping
	public ResponseEntity<ApiRespuesta<InscripcionResponseDto>> registrarInscripcion(@Valid @RequestBody InscripcionRequestDto request){
		InscripcionResponseDto nuevaInscripcion = servicio.registrarInscripcion(request);
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(ApiRespuesta.success("Inscripcion registrada", nuevaInscripcion));
	}
	
	@GetMapping("/{idAlumno}/alumno")
	public ResponseEntity<ApiRespuesta<List<InscripcionResponseDto>>> obtenerInscripcionesPorIdAlumno(
			@PathVariable Integer idAlumno,
			@PageableDefault(page = 0, size = 10, sort = "id") Pageable pageable){
		
		Page<InscripcionResponseDto> inscripciones = servicio.obtenerInscripcionesPorIdAlumno(idAlumno, pageable);
		return ResponseEntity.ok(ApiRespuesta.success("Inscripciones recuperadas", inscripciones.getContent(), inscripciones));
	}
	
	@GetMapping("/{idMateria}/materia")
	public ResponseEntity<ApiRespuesta<List<InscripcionResponseDto>>> obtenerInscripcionesPorIdMateria(
			@PathVariable Integer idMateria,
			@PageableDefault(page = 0, size = 10, sort = "id") Pageable pageable){
		
		Page<InscripcionResponseDto> inscripciones = servicio.obtenerInscripcionesPorIdMateria(idMateria, pageable);
		return ResponseEntity.ok(ApiRespuesta.success("Inscripciones recuperadas", inscripciones.getContent(), inscripciones));
	}
	
	@DeleteMapping("/{idInscripcion}")
	public ResponseEntity<ApiRespuesta<InscripcionResponseDto>> anularInscripcion(@PathVariable Integer idInscripcion) {
		InscripcionResponseDto borrable = servicio.anularInscripcion(idInscripcion);
		return ResponseEntity.ok(ApiRespuesta.success("Se borro exitosamente", borrable));
	}
}
