package com.bauti.Entidades;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonView;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "inscripcion")
public class Inscripcion {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonView(Vistas.Basico.class)
    private Integer id;
	
	@JsonView(Vistas.Basico.class)
	private Double notaFinal;
	
	@JsonView(Vistas.Basico.class)
	private String estado;
	
	@ManyToOne
	@JoinColumn(name = "idComision", nullable = false)
	@JsonView(Vistas.AlumnoDetalle.class)
	private Comision comision;
	
    @ManyToOne
    @JoinColumn(name = "idAlumno", nullable = false)
    @JsonView(Vistas.ComisionDetalle.class)
    private Alumno alumno;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Double getNotaFinal() {
		return notaFinal;
	}

	public void setNotaFinal(Double notaFinal) {
		this.notaFinal = notaFinal;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public Comision getComision() {
		return comision;
	}

	public void setComision(Comision comision) {
		this.comision = comision;
	}

	public Alumno getAlumno() {
		return alumno;
	}

	public void setAlumno(Alumno alumno) {
		this.alumno = alumno;
	}

	public Inscripcion(Integer id, Double notaFinal, String estado, Comision comision, Alumno alumno) {
		super();
		this.id = id;
		this.notaFinal = notaFinal;
		this.estado = estado;
		this.comision = comision;
		this.alumno = alumno;
	}

	public Inscripcion() {
		super();
	}

	@Override
	public int hashCode() {
		return Objects.hash(estado, id, notaFinal);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Inscripcion other = (Inscripcion) obj;
		return Objects.equals(estado, other.estado) && Objects.equals(id, other.id)
				&& Objects.equals(notaFinal, other.notaFinal);
	}
    
    
}
