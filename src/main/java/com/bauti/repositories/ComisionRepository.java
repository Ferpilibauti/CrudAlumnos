package com.bauti.repositories;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.bauti.entities.Comision;

@Repository
public interface ComisionRepository extends CrudRepository<Comision, Integer>{

	boolean existsByMateria_IdAndCicloLectivoAndCodigoHorarioComision(Integer idMateria,
																		String cicloLectivo,
																		Integer codigoHorarioComision);
	Page<Comision> findAllByMateria_Id(Integer idMateria, Pageable pageable);
	
	Optional<Comision> findByIdAndMateria_Id(Integer idComision, Integer idMateria);
	
}
