package com.bauti.Repositorios;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.bauti.Entidades.Materia;

@Repository
public interface MateriaRepository extends CrudRepository<Materia, Integer>{

	boolean existsByCodigo(Integer codigo);
}


