package com.bauti.Repositorios;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.CrudRepository;

import com.bauti.Entidades.Inscripcion;

public interface InscripcionRepository extends CrudRepository<Inscripcion, Integer> {
	Page<Inscripcion> findByAlumno_Id(Integer idAlumno, Pageable pageable);

	
	Page<Inscripcion> findByComision_Materia_Id(Integer idMateria, Pageable pageable);
	
	boolean existsByAlumno_idAndComision_Materia_id(Integer idAlumno, Integer idMateria);
	
	boolean existsByAlumno_IdAndComision_Id(Integer idAlumno, Integer idComision);
}
