package com.mainumby.base.service;

import java.util.List;

import com.mainumby.base.domain.Pais;
import com.mainumby.base.dto.PaisDto;

public interface PaisService {
	
	public PaisDto convertToDto(Object entity);
	
	public Pais convertToEntity(PaisDto dto);
	
	List<PaisDto> findAll() throws Exception;
	
	PaisDto store(PaisDto paisDto) throws Exception;
	
	PaisDto findById(Long paisId) throws Exception;
	
	PaisDto update(PaisDto paisDto, Long paisId) throws Exception;
	
	boolean deleteById(Long paisId) throws Exception;
	
	PaisDto findByNombre(String nombre) throws Exception;
	
}
