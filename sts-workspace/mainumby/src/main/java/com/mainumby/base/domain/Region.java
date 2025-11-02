package com.mainumby.base.domain;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name="regiones")
public class Region {
	
	//Mapeo de los campos.
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
    private Long id;
	
	@Column(name = "nombre", length=255, nullable=false, unique=true)
	private String nombre;
	
	@Column(name = "abreviatura", length=3, nullable=true)
	private String abreviatura;
	
	@Column(name = "subregion", length=255, nullable=true)
	private String subregion;
	
	
	@Column(name = "descripcion", length=255, nullable=true)
	private String descripcion;
	
	@ManyToOne
	@JoinColumn(name = "pais_id")
	//Pais pais;
	private Pais pais;
	
	@Column(name = "created_at", nullable=true)
	private Date createdAt;
	
	@Column(name = "updated_at", nullable=true)
	private Date updatedAt;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getAbreviatura() {
		return abreviatura;
	}

	public void setAbreviatura(String abreviatura) {
		this.abreviatura = abreviatura;
	}

	public String getSubregion() {
		return subregion;
	}

	public void setSubregion(String subregion) {
		this.subregion = subregion;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Pais getPais() {
		return pais;
	}

	public void setPais(Pais pais) {
		this.pais = pais;
	}
	
	public Date getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Date createdAt) {
		this.createdAt = createdAt;
	}

	public Date getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(Date updatedAt) {
		this.updatedAt = updatedAt;
	}

	@Override
	public String toString() {
		return "Region [id=" + id + ", nombre=" + nombre + ", abreviatura=" + abreviatura + ", subregion=" + subregion
				+ ", descripcion=" + descripcion + ", pais=" + pais + ", createdAt=" + createdAt + ", updatedAt="
				+ updatedAt + "]";
	}
	
}
