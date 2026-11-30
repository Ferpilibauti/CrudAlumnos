package com.bauti.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bauti.dtos.asignacion.AsignacionRequestDto;
import com.bauti.dtos.asignacion.AsignacionResponseDto;
import com.bauti.services.AsignacionService;
import com.bauti.utilities.ApiRespuesta;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/v1/asignaciones")
public class AsignacionController {
	
	private AsignacionService servicio;
	
	public AsignacionController(AsignacionService servicio) {
		this.servicio = servicio;
	}

	@GetMapping("/profesores/{idProfesor}")
	public ResponseEntity<ApiRespuesta<List<AsignacionResponseDto>>> obtenerAsignacionesPorDocente(@PathVariable Integer idProfesor){
		List<AsignacionResponseDto> asignaciones = servicio.obtenerAsignacionesPorDocente(idProfesor);
		return new ResponseEntity<ApiRespuesta<List<AsignacionResponseDto>>>(ApiRespuesta.success("Asignaciones Recuperadas", asignaciones), HttpStatus.OK);
	}
	
	@GetMapping("/comisiones/{idComision}")
	public ResponseEntity<ApiRespuesta<List<AsignacionResponseDto>>> obtenerAsignacionesPorComision(@PathVariable Integer idComision){
		List<AsignacionResponseDto> asignaciones = servicio.obtenerAsignacionesPorComision(idComision);
		return new ResponseEntity<ApiRespuesta<List<AsignacionResponseDto>>>(ApiRespuesta.success("Asignaciones recuperadas", asignaciones), HttpStatus.OK);
	}
	
	@GetMapping("/{idAsignacion}")
	public ResponseEntity<ApiRespuesta<AsignacionResponseDto>> obtenerAsignacionPorId(@PathVariable("idAsignacion") Integer id){
			AsignacionResponseDto asignacion = servicio.obtenerAsignacionPorId(id);
			return new ResponseEntity<ApiRespuesta<AsignacionResponseDto>>(ApiRespuesta.success("Asignacion encontrada", asignacion), HttpStatus.OK);
	}
	
	@DeleteMapping("/{idAsignacion}")
	public ResponseEntity<ApiRespuesta<AsignacionResponseDto>> eliminarAsignacion(@PathVariable("idAsignacion") Integer id){
		AsignacionResponseDto borrado = servicio.borrarAsignacion(id);
			return new ResponseEntity<ApiRespuesta<AsignacionResponseDto>>(ApiRespuesta.success("Asignacion borrada", borrado), HttpStatus.NO_CONTENT);
	}
	
	@PostMapping
	public ResponseEntity<ApiRespuesta<AsignacionResponseDto>> registrarAsignacion(@Valid @RequestBody AsignacionRequestDto request){
			AsignacionResponseDto nuevo = servicio.registrarAsignacion(request);
			return new ResponseEntity<ApiRespuesta<AsignacionResponseDto>>(ApiRespuesta.success("Asignacion registrada", nuevo), HttpStatus.CREATED);
	}
}
