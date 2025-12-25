package com.bauti.demo;
import java.util.List;
import java.util.Objects;

public class Alumno{
	private Integer id;
	private String nYAp;
	private List<String> materias;
	private String universidad;
	public Alumno() {
		super();
	}
	public Alumno(Integer id, String nYAp, List<String> materias, String universidad) {
		super();
		this.id = id;
		this.nYAp = nYAp;
		this.materias = materias;
		this.universidad = universidad;
	}
	@Override
	public int hashCode() {
		return Objects.hash(id, materias, nYAp, universidad);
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
		return Objects.equals(id, other.id) && Objects.equals(materias, other.materias)
				&& Objects.equals(nYAp, other.nYAp) && Objects.equals(universidad, other.universidad);
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getNYAp() {
		return nYAp;
	}
	public void setNYAp(String nYAp) {
		this.nYAp = nYAp;
	}
	public List<String> getMaterias() {
		return materias;
	}
	public void setMaterias(List<String> materias) {
		this.materias = materias;
	}
	public String getUniversidad() {
		return universidad;
	}
	public void setUniversidad(String universidad) {
		this.universidad = universidad;
	}
	
}