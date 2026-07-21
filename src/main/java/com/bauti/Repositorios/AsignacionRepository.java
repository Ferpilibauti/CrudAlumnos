package com.bauti.Repositorios;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.bauti.Entidades.AsignacionDocente;

@Repository
public interface AsignacionRepository extends CrudRepository<AsignacionDocente, Integer>{

	Iterable<AsignacionDocente> findAllByProfesor_Id(Integer idProfesor);
	
	Iterable<AsignacionDocente> findAllByComision_Id(Integer idComision);
	
	boolean existsByProfesor_IdAndComision_Id(Integer idProfesor, Integer idComision);
	
}