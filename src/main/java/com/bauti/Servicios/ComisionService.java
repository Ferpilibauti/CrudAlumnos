package com.bauti.Servicios;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.bauti.Entidades.Comision;


public interface ComisionService {
	
	public Comision registrarComision(Integer idMateria, String cicloLectivo, Integer codigoHorarioComision);
	
	public Page<Comision> obtenerComisionesMateria(Integer idMateria, Pageable pageable);
	
	public Comision obtenerComisionMateria(Integer idComision, Integer idMateria);
	
	public Comision actualizacionParcialComision(Integer id, Comision comision);
	
	public Comision borrarComision(Integer id);
}