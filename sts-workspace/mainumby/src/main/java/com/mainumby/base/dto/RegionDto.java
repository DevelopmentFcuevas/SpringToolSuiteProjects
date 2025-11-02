package com.mainumby.base.dto;

import java.util.Date;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class RegionDto {
	
	private Long id;
	
	@NotNull(message = "Nombre es obligatorio.")
	@Size(min = 2, max = 255, message = "Nombre debe tener entre 2 y 255 caracteres")
	private String nombre;
	
	@Size(max = 3, message = "Abreviatura puede debe tener hasta 3 caracteres")
	private String abreviatura;
	
	@Size(max = 255)
	private String subregion;
	
	@Size(max = 255)
	private String descripcion;
	
	//private Long paisId;
	//private String paisId;
	private PaisDto pais;
	
	private Date createdAt;
	
	private Date updatedAt;

	
	public RegionDto() {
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

	//public Long getPaisId() {
	//	return paisId;
	//}

	//public void setPaisId(Long paisId) {
	//	this.paisId = paisId;
	//}
	
	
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


	//public String getPaisId() {
	//	return paisId;
	//}

	//public void setPaisId(String paisId) {
	//	this.paisId = paisId;
	//}
	
	public PaisDto getPais() {
		return pais;
	}


	public void setPais(PaisDto pais) {
		this.pais = pais;
	}
	
	
}
