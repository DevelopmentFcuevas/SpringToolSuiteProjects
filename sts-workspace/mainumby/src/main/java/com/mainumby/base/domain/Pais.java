package com.mainumby.base.domain;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

//import io.swagger.annotations.ApiModelProperty;

@Entity
@Table(name="paises")
public class Pais implements Serializable {
	
	//mapeo de los campos de la BD.
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;


	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
    private Long id;
	
	
	@NotNull(message = "El campo nombre no puede ser nulo")
	@NotEmpty(message = "El campo nombre no puede ser nulo")
	@NotBlank(message = "El campo nombre no puede estar en blanco")
	@Size(min = 2, max = 255, message = "El campo nombre debe tener entre 2 y 255 caracteres")
	@Column(name = "nombre", length = 255, nullable = false, unique = true)
	/*@ApiModelProperty(notes = "Nombre de Pais", example = "PARAGUAY", required = true)*/
	private String nombre;
	
	@Column(name = "abreviatura", length=3, nullable=true)
	private String abreviatura;
	
	@OneToMany(mappedBy = "pais")
	List<Region> regiones;
	//Set<Region> regiones;
	
	@Column(name = "created_at", nullable=true)
	private Date createdAt;
	
	@Column(name = "updated_at", nullable=true)
	private Date updatedAt;
	
	
	
	public Pais() {
		//
	}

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
		return "Pais [id=" + id + ", nombre=" + nombre + ", abreviatura=" + abreviatura + ", createdAt=" + createdAt
				+ ", updatedAt=" + updatedAt + ", regiones=" + regiones + "]";
	}

	

}
