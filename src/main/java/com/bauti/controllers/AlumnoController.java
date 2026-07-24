package com.bauti.controllers;

import java.util.List;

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

import com.bauti.dtos.alumno.AlumnoRequestDto;
import com.bauti.dtos.alumno.AlumnoResponseDto;
import com.bauti.dtos.inscripcion.InscripcionResponseDto;
import com.bauti.services.AlumnoService;
import com.bauti.utilities.ApiRespuesta;
import jakarta.validation.Valid;

@RestController
@RequestMapping("api/v1/alumnos")
public class AlumnoController{

	
	private AlumnoService servicio;
	
	public AlumnoController(AlumnoService servicio) {
		this.servicio = servicio;
	}

	@GetMapping
	public ResponseEntity<ApiRespuesta<List<AlumnoResponseDto>>> getAlumnos(
			@PageableDefault(page = 0, size = 10, sort = "id") Pageable pageable){
		Page<AlumnoResponseDto> alumnos = servicio.obtenerAlumnos(pageable);

		ApiRespuesta<List<AlumnoResponseDto>> respuesta = ApiRespuesta.success("Usuarios recuperados", alumnos.getContent(), alumnos);
		return new ResponseEntity<ApiRespuesta<List<AlumnoResponseDto>>>(respuesta, HttpStatus.OK);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ApiRespuesta<AlumnoResponseDto>> getAlumnosById(@PathVariable Integer id){
		AlumnoResponseDto alumno = servicio.obtenerAlumnoPorId(id);
		return new ResponseEntity<ApiRespuesta<AlumnoResponseDto>>(ApiRespuesta.success("Alumno Encontrado",alumno), HttpStatus.OK);
	}
	
	@PostMapping
	public ResponseEntity<ApiRespuesta<AlumnoResponseDto>> agregarAlumno(@Valid @RequestBody AlumnoRequestDto request) {
		AlumnoResponseDto nuevo = servicio.registrarAlumno(request);
			return new ResponseEntity<ApiRespuesta<AlumnoResponseDto>>(ApiRespuesta.success("Alumno creado exitosamente", nuevo), HttpStatus.CREATED);		
	}
	
	@PatchMapping("/{id}")
	public ResponseEntity<ApiRespuesta<AlumnoResponseDto>> actualizarParcialAlumno(@PathVariable Integer id, 
														 @RequestBody AlumnoRequestDto alumno ) {
		return new ResponseEntity<ApiRespuesta<AlumnoResponseDto>>(ApiRespuesta.success("El alumno fue actualizado", servicio.actualizacionParcialAlumno(id, alumno)), HttpStatus.OK);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ApiRespuesta<AlumnoResponseDto>> borrarAlumno(@PathVariable Integer id) {
		servicio.borrarAlumno(id);
		return new ResponseEntity <ApiRespuesta<AlumnoResponseDto>>(ApiRespuesta.success("El alumno fue borrado", null), HttpStatus.NO_CONTENT);
	}

	@GetMapping("/{id}/materias")
	public ResponseEntity<ApiRespuesta<List<InscripcionResponseDto>>> obtenerMateriasPorId(@PathVariable Integer id) {
		return new ResponseEntity<ApiRespuesta<List<InscripcionResponseDto>>>(ApiRespuesta.success("Se encontro la historia academica", servicio.obtenerMateriasPorId(id)), HttpStatus.OK);
	}
}
