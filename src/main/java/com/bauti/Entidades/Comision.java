package com.bauti.Entidades;

import java.util.Objects;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonView;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "comision")
public class Comision {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@JsonView(Vistas.Basico.class)
	private Integer id;
	
	@JsonView(Vistas.Basico.class)
	private String cicloLectivo;
	
	@JsonView(Vistas.Basico.class)
	private Integer codigoHorarioComision;
	
	@ManyToOne
	@JoinColumn(name = "idMateria", nullable = false)
	@JsonView(Vistas.Basico.class)
	private Materia materia;
	
	@OneToMany(mappedBy = "comision", cascade = CascadeType.ALL, orphanRemoval = true)
	@JsonView(Vistas.ComisionDetalle.class)
	private Set<AsignacionDocente> asignacionProfesores;
	
	public Comision(Integer id, String cicloLectivo, Integer codigoHorarioComision, Materia materia,
			Set<AsignacionDocente> asignacionProfesores) {
		super();
		this.id = id;
		this.cicloLectivo = cicloLectivo;
		this.codigoHorarioComision = codigoHorarioComision;
		this.materia = materia;
		this.asignacionProfesores = asignacionProfesores;
	}

	public Comision() {
		super();
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getCicloLectivo() {
		return cicloLectivo;
	}

	public void setCicloLectivo(String cicloLectivo) {
		this.cicloLectivo = cicloLectivo;
	}

	public Integer getCodigoHorarioComision() {
		return codigoHorarioComision;
	}

	public void setCodigoHorarioComision(Integer codigoHorarioComision) {
		this.codigoHorarioComision = codigoHorarioComision;
	}

	public Materia getMateria() {
		return materia;
	}

	public void setMateria(Materia materia) {
		this.materia = materia;
	}

	public Set<AsignacionDocente> getAsignacionProfesores() {
		return asignacionProfesores;
	}

	public void setAsignacionProfesores(Set<AsignacionDocente> asignacionProfesores) {
		this.asignacionProfesores = asignacionProfesores;
	}

	@Override
	public int hashCode() {
		return Objects.hash(cicloLectivo, codigoHorarioComision, id);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Comision other = (Comision) obj;
		return Objects.equals(cicloLectivo, other.cicloLectivo)
				&& Objects.equals(codigoHorarioComision, other.codigoHorarioComision) && Objects.equals(id, other.id);
	}
	
}
