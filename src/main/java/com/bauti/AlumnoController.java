package com.bauti;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/alumnos")
public class AlumnoController{

	
	private AlumnoRepository repositorio;
	
	public AlumnoController(AlumnoRepository repositorio) {
		this.repositorio = repositorio;
	}

	@GetMapping
	public List<Alumno> getalumnos(){
		return (List<Alumno>) repositorio.findAll();
	}
	
	@PostMapping
	public Alumno agregarAlumno(@RequestBody Alumno alumno) {
		repositorio.save(alumno);
		return alumno;
	}
	
	@PutMapping("/{id}")
	public Alumno actualizarAlumno(@PathVariable Integer id, @RequestBody Alumno alumno ) {
		Optional<Alumno> buscado = repositorio.findById(id);
		if(buscado.isPresent()) {
			repositorio.save(alumno);
			return alumno;
		}
		return null;
	}
	
	@DeleteMapping("/{id}")
	public String borrarAlumno(@PathVariable Integer id) {
		Alumno alumno = repositorio.findById(id).get();
		repositorio.delete(alumno);
		return "Borrado exitosamente";
	}
}
