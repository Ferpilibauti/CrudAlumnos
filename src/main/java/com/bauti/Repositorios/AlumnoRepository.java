package com.bauti.Repositorios;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.bauti.Entidades.Alumno;

@Repository
public interface AlumnoRepository extends CrudRepository<Alumno, Integer>{

	Page<Alumno> findAll(Pageable pageable);

}