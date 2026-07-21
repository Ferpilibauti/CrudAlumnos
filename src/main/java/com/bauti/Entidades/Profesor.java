package com.bauti.Entidades;

import java.util.List;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonView;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "profesor")
public class Profesor {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY, generator = "profesor_id_seq")
	@JsonView(Vistas.Basico.class)
	private Integer id;
	
	@JsonView(Vistas.Basico.class)
	private String nYAp;
	
	@JsonView(Vistas.Basico.class)
	private String legajo;
	
	@OneToMany(mappedBy = "profesor", cascade = CascadeType.ALL, orphanRemoval = true)
	@JsonView(Vistas.ProfesorDetalle.class)
	private List<AsignacionDocente> asignaciones;
	
	public Profesor(Integer id, String nYAp, String legajo, List<AsignacionDocente> asignaciones) {
		super();
		this.id = id;
		this.nYAp = nYAp;
		this.legajo = legajo;
		this.asignaciones = asignaciones;
	}
	
	public Profesor() {
		super();
	}


	public List<AsignacionDocente> getAsignaciones() {
		return asignaciones;
	}
	public void setAsignaciones(List<AsignacionDocente> asignaciones) {
		this.asignaciones = asignaciones;
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getnYAp() {
		return nYAp;
	}
	public void setnYAp(String nYAp) {
		this.nYAp = nYAp;
	}
	public String getLegajo() {
		return legajo;
	}
	public void setLegajo(String legajo) {
		this.legajo = legajo;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, legajo, nYAp);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Profesor other = (Profesor) obj;
		return Objects.equals(id, other.id) && Objects.equals(legajo, other.legajo) && Objects.equals(nYAp, other.nYAp);
	}
	
}
