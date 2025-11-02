package com.mainumby.base.dto;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.UniqueConstraint;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

//import io.swagger.annotations.ApiModelProperty;

public class PaisDto {
	
	/*@ApiModelProperty(notes = "El campo identificador del registro", name = "id")*/
	private Long id;
	
	@NotNull(message = "El campo nombre no puede ser nulo")
	@NotEmpty(message = "El campo nombre no puede estar vacio")
	@NotBlank(message = "El campo nombre no puede estar en blanco")
	@Size(min = 2, max = 255, message = "El campo nombre debe tener entre 2 y 255 caracteres")
	/*@UniqueConstraint(columnNames = { "nombre" })*/
	/*@Column(name = "nombre", unique = true)*/
	/*@ApiModelProperty(notes = "Nombre de Pais", example = "PARAGUAY", required = true, name = "nombre")*/
	private String nombre;
	
	@Size(max = 3, message = "Abreviatura puede debe tener hasta 3 caracteres")
	/*@ApiModelProperty(notes = "Una forma abreviada del registro", example = "PY", name = "abreviatura")*/
	private String abreviatura;
	
	/*@ApiModelProperty(notes = "Indica la fecha de creacion del registro", name = "createdAt")*/
	private Date createdAt;
	
	/*@ApiModelProperty(notes = "Indica la fecha de actualizacion del registro", name = "updatedAt")*/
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
		return "PaisDto [id=" + id + ", nombre=" + nombre + ", abreviatura=" + abreviatura + ", createdAt=" + createdAt
				+ ", updatedAt=" + updatedAt + "]";
	}
	
	
}
