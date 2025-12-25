package com.bauti.demo;

import java.util.ArrayList;
import java.util.List;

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
public class AlumnoController {

	
	private List<Alumno> alumnos = new ArrayList<>();
	
	public AlumnoController() {
		alumnos.add(new Alumno(
				1,
				"Bautista Rios Di Gaeta",
				List.of("Redes, Sisops, Principios Diseño, Paradigmas"),
				"UNLAM"
				));
		alumnos.add(new  Alumno(
				2,
				"Samuel Gallardo",
				List.of("Redes, Sisops, Analisis Sistemas, Algoritmos"),
				"UNLAM"
				));
	}

	@GetMapping
	public List<Alumno> getalumnos(){
		return alumnos;
	}
	
	@PostMapping
	public Alumno agregarAlumno(@RequestBody Alumno alumno) {
		alumnos.add(alumno);
		return alumno;
	}
	
	@PutMapping("/{id}")
	public Alumno actualizarAlumno(@PathVariable Integer id, @RequestBody Alumno alumno ) {
		for(Alumno a : alumnos) {
			if(a.getId().equals(id)) {
				a.setMaterias(alumno.getMaterias());
				a.setNYAp(alumno.getNYAp());
				a.setUniversidad(alumno.getUniversidad());
				return a;
			}
		}
		return null;
	}
	
	@DeleteMapping("/{id}")
	public String actualizarAlumno(@PathVariable Integer id) {
		boolean borrado = alumnos.removeIf(a -> a.getId().equals(id));
		if(borrado) {
			return "Alumno borrado exitosamente";
		}
		else {
			return "No se encontro el alumno con Id " + id; 
		}
	}
}
