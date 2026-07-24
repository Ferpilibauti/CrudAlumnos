package com.bauti.controllers;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import com.bauti.dtos.profesor.ProfesorRequestDto;
import com.bauti.dtos.profesor.ProfesorResponseDto;
import com.bauti.services.ProfesorService;
import com.bauti.utilities.ApiRespuesta;

@RestController
@RequestMapping("api/v1/profesores")
public class ProfesorController {

	private final ProfesorService servicio;
	
	public ProfesorController(ProfesorService servicio) {
		this.servicio = servicio;
	}
	
	@GetMapping
	public ResponseEntity<ApiRespuesta<List<ProfesorResponseDto>>> getProfesores(
			@PageableDefault(page = 0, size = 10, sort = "id") Pageable pageable){
		Page<ProfesorResponseDto> profesores = servicio.obtenerProfesores(pageable);
		return ResponseEntity.ok(ApiRespuesta.success("Profesores recuperados", profesores.getContent(), profesores));
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ApiRespuesta<ProfesorResponseDto>> getProfesor(@PathVariable Integer id){
		ProfesorResponseDto buscado = servicio.obtenerProfesorPorId(id);
		return ResponseEntity.ok(ApiRespuesta.success("Profesor Encontrado", buscado));
	}
	
	@PostMapping
	public ResponseEntity<ApiRespuesta<ProfesorResponseDto>> registrarProfesor(@Valid @RequestBody ProfesorRequestDto request){
		ProfesorResponseDto nuevo = servicio.registrarProfesor(request);
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(ApiRespuesta.success("Profesor Registrado", nuevo));
	}
	
	@PatchMapping("/{id}")
	public ResponseEntity<ApiRespuesta<ProfesorResponseDto>> actualizarParcialProfesor(
			@PathVariable Integer id, @RequestBody ProfesorRequestDto request){
		return ResponseEntity.ok(ApiRespuesta.success("Profesor actualizado", servicio.actualizacionParcialProfesor(id, request)));
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ApiRespuesta<Void>> borrarProfesor(@PathVariable Integer id){
		servicio.borrarProfesor(id);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
	}
}