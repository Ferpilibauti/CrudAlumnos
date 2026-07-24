package com.bauti.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.bauti.entities.Materia;

@Repository
public interface MateriaRepository extends CrudRepository<Materia, Integer>{

	boolean existsByCodigo(Integer codigo);
}


