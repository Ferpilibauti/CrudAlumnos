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
@Table(name = "alumnos")
public class Alumno{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY, generator = "alumno_id_seq")
	@JsonView(Vistas.Basico.class)
	private Integer id;
	
	@JsonView(Vistas.Basico.class)
	private String nYAp;
	
	@OneToMany(mappedBy = "alumno", cascade = CascadeType.ALL, orphanRemoval = true)
	@JsonView(Vistas.AlumnoDetalle.class)
	private List<Inscripcion> historiaAcademica;
	
	@JsonView(Vistas.Basico.class)
	private String universidad;
	
	public Alumno() {
		super();
	}

	public Alumno(Integer id, String nYAp, List<Inscripcion> historiaAcademica, String universidad) {
		super();
		this.id = id;
		this.nYAp = nYAp;
		this.historiaAcademica = historiaAcademica;
		this.universidad = universidad;
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(id, nYAp, universidad);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Alumno other = (Alumno) obj;
		return Objects.equals(id, other.id) && Objects.equals(nYAp, other.nYAp)
				&& Objects.equals(universidad, other.universidad);
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public List<Inscripcion> getHistoriaAcademica() {
		return historiaAcademica;
	}
	public void setHistoriaAcademica(List<Inscripcion> historiaAcademica) {
		this.historiaAcademica = historiaAcademica;
	}

	public String getNYAp() {
		return nYAp;
	}
	public void setNYAp(String nYAp) {
		this.nYAp = nYAp;
	}
	
	public String getUniversidad() {
		return universidad;
	}
	public void setUniversidad(String universidad) {
		this.universidad = universidad;
	}
	
}