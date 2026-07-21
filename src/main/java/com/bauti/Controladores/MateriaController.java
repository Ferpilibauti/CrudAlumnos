package com.bauti.Controladores;

import java.util.Optional;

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

import com.bauti.Entidades.Materia;
import com.bauti.Entidades.Vistas;
import com.bauti.Servicios.MateriaService;
import com.bauti.utilities.ApiRespuesta;
import com.fasterxml.jackson.annotation.JsonView;

@RestController
@RequestMapping("api/v1/materias")
public class MateriaController {
	private MateriaService servicio;

	public MateriaController(MateriaService servicio) {
		this.servicio = servicio;
	}
	
	@GetMapping
	@JsonView(Vistas.Basico.class)
	public ResponseEntity<ApiRespuesta<Iterable<Materia>>> obtenerMaterias(){
		return new ResponseEntity<>(ApiRespuesta.success("Materias recuperadas", servicio.obtenerMaterias(), null), HttpStatus.OK);
	}
	
	@GetMapping("/{id}")
	@JsonView(Vistas.MateriaDetalle.class)
	public ResponseEntity<ApiRespuesta<Materia>> obtenerMateriaPorId(@PathVariable Integer id){
		Optional<Materia> materia = servicio.obtenerMateriaPorId(id);
		if(materia.isPresent()) {
			return new ResponseEntity<>(ApiRespuesta.success("Materia recuperada", materia.get(), null), HttpStatus.OK);
		}
		return new ResponseEntity<>(ApiRespuesta.error("Materia no encontrada", null), HttpStatus.NOT_FOUND);
	}
	
	@JsonView(Vistas.Basico.class)
	@PostMapping
	public ResponseEntity<?> agregarMateria(@RequestBody MateriaRequest request) {
		try {
			Materia nueva = servicio.salvarMateria(request.getCodigo(), request.getNombre(), request.getCargaHoraria());
			return new ResponseEntity<Materia>(nueva, HttpStatus.CREATED);			
		} catch(RuntimeException e) {
			return ResponseEntity.badRequest().body(e.getMessage());
		}
	}
	
	@JsonView(Vistas.Basico.class)
	@PatchMapping("/{id}")
	public ResponseEntity<ApiRespuesta<Materia>> actualizarParcialMateria(@PathVariable Integer id, 
														  @RequestBody Materia materia ) {
		if(!servicio.existePorIdMateria(id)) {
			return new ResponseEntity<>(ApiRespuesta.error("La materia no existe", null), HttpStatus.NOT_FOUND);
		}
		return new ResponseEntity<>(ApiRespuesta.success("Materia actualizada", servicio.actualizacionParcialMateria(id, materia), null), HttpStatus.OK);
	}
	
	@JsonView(Vistas.Basico.class)
	@DeleteMapping("/{id}")
	public ResponseEntity<ApiRespuesta<Materia>> borrarMateria(@PathVariable Integer id) {
		servicio.borrarMateria(id);
		return new ResponseEntity<>(ApiRespuesta.error("Materia Borrada", null), HttpStatus.NO_CONTENT);
	}
	
	public static class MateriaRequest{
		private String nombre;
		private Integer codigo;
		private Integer cargaHoraria;
		public String getNombre() {
			return nombre;
		}
		public void setNombre(String nombre) {
			this.nombre = nombre;
		}
		public Integer getCodigo() {
			return codigo;
		}
		public void setCodigo(Integer codigo) {
			this.codigo = codigo;
		}
		public Integer getCargaHoraria() {
			return cargaHoraria;
		}
		public void setCargaHoraria(Integer cargaHoraria) {
			this.cargaHoraria = cargaHoraria;
		}
		
	}
}
