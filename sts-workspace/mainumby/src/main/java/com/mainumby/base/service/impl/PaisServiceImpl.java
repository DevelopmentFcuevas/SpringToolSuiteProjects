package com.mainumby.base.service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mainumby.base.domain.Pais;
import com.mainumby.base.dto.PaisDto;
import com.mainumby.base.repository.PaisRepository;
import com.mainumby.base.service.PaisService;

@Service
@Transactional
public class PaisServiceImpl implements PaisService {
	
	@Autowired
	private PaisRepository paisRepository;
	
	@Autowired
	ModelMapper modelMapper;
	
	private static final String RECORD_NOT_FOUND_BY_ID = "No se encontro ningun Registro con el ID proporcionado en la Base de datos.";
	private static final String NO_RECORD_FOUND = "No se encontro ningun Registro en la Base de datos.";
	
	@Override
	public PaisDto convertToDto(Object entity) {
		PaisDto dto = modelMapper.map((Pais)entity, PaisDto.class);
		return dto;
	}
	
	@Override
	public Pais convertToEntity(PaisDto dto) {
		Pais pais = modelMapper.map(dto, Pais.class);
		return pais;
	}
	
	
	
	
	
	@Override
	public List<PaisDto> findAll() throws Exception {
		
		List<PaisDto> list = new ArrayList<PaisDto>();
		
		List<Pais> paises = paisRepository.findAll();
		
		if (paises == null) {
			throw new Exception(NO_RECORD_FOUND);
		} else {
			for (Pais pais : paises) {
				PaisDto paisDto = convertToDto(pais);
				list.add(paisDto);
			}
		}
		
		return list;
	}
	
	
	
	
	
	
	@Override
	public PaisDto store(PaisDto paisDto) throws Exception {
		Date fechaActual = new Date();
		Pais pais = convertToEntity(paisDto);
		pais.setNombre(pais.getNombre().toUpperCase());
		pais.setAbreviatura(pais.getAbreviatura().toUpperCase());
		pais.setCreatedAt(fechaActual);
		pais.setUpdatedAt(fechaActual);
		paisRepository.save(pais);
		PaisDto dto = convertToDto(pais);
		return dto;
	}
	
	
	@Override
	public PaisDto findById(Long paisId) throws Exception {	
		Optional<Pais> entidad = paisRepository.findById(paisId);
		Pais pais;
		if (entidad.isPresent()) {
			pais = entidad.get();
		} else {
			throw new Exception(RECORD_NOT_FOUND_BY_ID);
		}
		return convertToDto(pais);
	}
	
	
	@Override
	public PaisDto update(PaisDto paisDto, Long paisId) throws Exception {
		Optional<Pais> entidad = paisRepository.findById(paisId);
		Pais pais;
		if (entidad.isPresent()) {
			pais = entidad.get();
		} else {
			throw new Exception(RECORD_NOT_FOUND_BY_ID);
		}
		Date fechaActual = new Date();
		pais.setNombre(paisDto.getNombre().toUpperCase());
		pais.setAbreviatura(paisDto.getAbreviatura().toUpperCase());
		pais.setUpdatedAt(fechaActual);
		paisRepository.save(pais);
		
		PaisDto dto = convertToDto(pais);
		return dto;
	}
	
	@Override
	public boolean deleteById(Long paisId) throws Exception {
		
		Optional<Pais> entidad = paisRepository.findById(paisId);
		boolean bandera = false;
		
		if (entidad.isPresent()) {
			paisRepository.deleteById(paisId);
			bandera = true;
		} else {
			throw new Exception(RECORD_NOT_FOUND_BY_ID);
		}

		return bandera;
	}
	
	
	@Override
	public PaisDto findByNombre(String nombre) throws Exception {
		Pais pais;
		
		pais = paisRepository.findByNombre(nombre);
		if (null == pais) {
			throw new Exception("No se encontro Pais con el nombre: " + nombre);
		}
		
		//return pais;
		return convertToDto(pais);
	}
	
}
