package com.bauti.entities;

import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class AsignacionDocente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "idProfesor", nullable = false)
    private Profesor profesor;

    @ManyToOne
    @JoinColumn(name = "idComision", nullable = false)
    private Comision comision;

    private String cargo;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Profesor getProfesor() {
		return profesor;
	}

	public void setProfesor(Profesor profesor) {
		this.profesor = profesor;
	}

	public Comision getComision() {
		return comision;
	}

	public void setComision(Comision comision) {
		this.comision = comision;
	}

	public String getCargo() {
		return cargo;
	}

	public void setCargo(String cargo) {
		this.cargo = cargo;
	}

	public AsignacionDocente(Integer id, Profesor profesor, Comision comision, String cargo) {
		super();
		this.id = id;
		this.profesor = profesor;
		this.comision = comision;
		this.cargo = cargo;
	}

	public AsignacionDocente() {
		super();
	}

	@Override
	public int hashCode() {
		return Objects.hash(cargo, id);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		AsignacionDocente other = (AsignacionDocente) obj;
		return Objects.equals(cargo, other.cargo) && Objects.equals(id, other.id);
	}
    
    
}