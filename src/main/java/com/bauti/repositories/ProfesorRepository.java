package com.bauti.repositories;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.bauti.entities.Profesor;

@Repository
public interface ProfesorRepository extends CrudRepository<Profesor, Integer>{
	
	boolean existsByLegajo(String legajo);
	
	Page<Profesor> findAll(Pageable pageable);
}
