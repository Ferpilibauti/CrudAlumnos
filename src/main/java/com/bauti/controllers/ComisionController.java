package com.bauti.controllers;

import java.util.List;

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

import com.bauti.dtos.comision.ComisionRequestDto;
import com.bauti.dtos.comision.ComisionResponseDto;
import com.bauti.services.ComisionService;
import com.bauti.utilities.ApiRespuesta;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/v1/comisiones")
public class ComisionController {

	private ComisionService servicioComision;
	
	public ComisionController(ComisionService servicioComision) {
		this.servicioComision = servicioComision;
	}



	@GetMapping("{idMateria}/materia")
	public ResponseEntity<ApiRespuesta<List<ComisionResponseDto>>> obtenerComisionesMateria(@PathVariable Integer idMateria,
			@PageableDefault(page = 0, size = 10, sort = "id") Pageable pageable){
		Page<ComisionResponseDto> comisiones = servicioComision.obtenerComisionesMateria(idMateria, pageable);
		return new ResponseEntity<ApiRespuesta<List<ComisionResponseDto>>>(ApiRespuesta.success("Comisiones recuperadas", comisiones.getContent(), comisiones),HttpStatus.OK);
	}
	
	@GetMapping("/{idMateria}/materia/{idComision}")
	public ResponseEntity<ApiRespuesta<ComisionResponseDto>> obtenerComisionMateria(@PathVariable Integer idComision, @PathVariable Integer idMateria){
		ComisionResponseDto obtenida = servicioComision.obtenerComisionMateria(idComision, idMateria);
			return new ResponseEntity<ApiRespuesta<ComisionResponseDto>>(ApiRespuesta.success("Comision recuperada", obtenida) ,HttpStatus.OK);
	}
	
	@PostMapping
	public ResponseEntity<ApiRespuesta<ComisionResponseDto>> registrarComision(@Valid @RequestBody ComisionRequestDto nueva){
		ComisionResponseDto comision = servicioComision.registrarComision(nueva);
			return ResponseEntity.created(null).body(ApiRespuesta.success("Se creo la comision", comision));
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ApiRespuesta<ComisionResponseDto>> borrarComision(@PathVariable Integer id){
			servicioComision.borrarComision(id);
			return new ResponseEntity<ApiRespuesta<ComisionResponseDto>>(ApiRespuesta.success("Comision borrada", null), HttpStatus.NO_CONTENT);
	}
}




