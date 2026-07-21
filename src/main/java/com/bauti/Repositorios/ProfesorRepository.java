package com.bauti.Repositorios;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.bauti.Entidades.Profesor;

@Repository
public interface ProfesorRepository extends CrudRepository<Profesor, Integer>{
	
	boolean existsByLegajo(String legajo);
	
	Page<Profesor> findAll(Pageable pageable);
}
