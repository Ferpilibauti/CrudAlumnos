package com.bauti.Entidades;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonView;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "materia")
public class Materia {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY, generator = "materia_id_seq")
	@JsonView(Vistas.Basico.class)
	private Integer id;
	
	@JsonView(Vistas.Basico.class)
	private String nombre;
	
	@JsonView(Vistas.Basico.class)
	private Integer codigo;
	
	@JsonView(Vistas.MateriaDetalle.class)
	private Integer cargaHoraria;
	
	public Materia(Integer id, String nombre, Integer codigo, Integer cargaHoraria) {
		this.id = id;
		this.nombre = nombre;
		this.codigo = codigo;
		this.cargaHoraria = cargaHoraria;
	}
	
	public Materia() {
		super();
	}

	@Override
	public int hashCode() {
		return Objects.hash(cargaHoraria, codigo, nombre);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Materia other = (Materia) obj;
		return Objects.equals(cargaHoraria, other.cargaHoraria) && Objects.equals(codigo, other.codigo)
				&& Objects.equals(nombre, other.nombre);
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public Integer getCodigo() {
		return codigo;
	}
	public void setCodigo(Integer codigo) {
		this.codigo = codigo;
	}
	public Integer getCargaHoraria() {
		return cargaHoraria;
	}
	public void setCargaHoraria(Integer cargaHoraria) {
		this.cargaHoraria = cargaHoraria;
	}
}
