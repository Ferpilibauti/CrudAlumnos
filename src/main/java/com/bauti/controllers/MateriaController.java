package com.bauti.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import com.bauti.dtos.materia.MateriaRequestDto;
import com.bauti.dtos.materia.MateriaResponseDto;
import com.bauti.services.MateriaService;
import com.bauti.utilities.ApiRespuesta;

@RestController
@RequestMapping("api/v1/materias")
public class MateriaController {
	
	private final MateriaService servicio;

	public MateriaController(MateriaService servicio) {
		this.servicio = servicio;
	}
	
	@GetMapping
	public ResponseEntity<ApiRespuesta<List<MateriaResponseDto>>> obtenerMaterias(){
		return ResponseEntity.ok(ApiRespuesta.success("Materias recuperadas", servicio.obtenerMaterias()));
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ApiRespuesta<MateriaResponseDto>> obtenerMateriaPorId(@PathVariable Integer id){
		MateriaResponseDto materia = servicio.obtenerMateriaPorId(id);
		return ResponseEntity.ok(ApiRespuesta.success("Materia recuperada", materia));
	}
	
	@PostMapping
	public ResponseEntity<ApiRespuesta<MateriaResponseDto>> agregarMateria(@Valid @RequestBody MateriaRequestDto request) {
		MateriaResponseDto nueva = servicio.salvarMateria(request);
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(ApiRespuesta.success("Materia creada", nueva));			
	}
	
	@PatchMapping("/{id}")
	public ResponseEntity<ApiRespuesta<MateriaResponseDto>> actualizarParcialMateria(
			@PathVariable Integer id, @RequestBody MateriaRequestDto materia ) {
		return ResponseEntity.ok(ApiRespuesta.success("Materia actualizada", servicio.actualizacionParcialMateria(id, materia)));
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ApiRespuesta<Void>> borrarMateria(@PathVariable Integer id) {
		servicio.borrarMateria(id);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
	}
}