package com.mainumby.base.service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mainumby.base.domain.Pais;
import com.mainumby.base.domain.Region;
import com.mainumby.base.dto.PaisDto;
import com.mainumby.base.dto.RegionDto;
import com.mainumby.base.repository.PaisRepository;
import com.mainumby.base.repository.RegionRepository;
import com.mainumby.base.service.RegionService;

@Service
@Transactional
public class RegionServiceImpl implements RegionService {
	
	@Autowired
	private RegionRepository regionRepository;
	
	@Autowired
	private PaisRepository paisRepository;
	
	@Autowired
	ModelMapper modelMapper;
	
	private static final String RECORD_NOT_FOUND_BY_ID = "No se encontro ningun Registro con el ID proporcionado en la Base de datos.";
	private static final String NO_RECORD_FOUND = "No se encontro ningun Registro en la Base de datos.";

	private static final Logger log = LoggerFactory.getLogger(RegionServiceImpl.class);
	
	
	@Override
	public RegionDto convertToDto(Object entity) {
		RegionDto dto = modelMapper.map((Region)entity, RegionDto.class);
		return dto;
	}
	
	@Override
	public Region convertToEntity(RegionDto dto) {
		Region region = modelMapper.map(dto, Region.class);
		return region;
	}
	
	
	//@Override
	//public List<Region> findAll() throws Exception {
	//	List<Region> regiones;
		
	//	regiones = regionRepository.findAll();
	//	if (null == regiones) {
	//		throw new Exception(NO_RECORD_FOUND);
	//	}
		
	//	return regiones;
	//}
	@Override
	public List<RegionDto> findAll() throws Exception {
		List<RegionDto> list = new ArrayList<>();
		
		List<Region> regiones = regionRepository.findAll();
		
		if (null == regiones) {
			throw new Exception(NO_RECORD_FOUND);
		} else {
			for (Region region : regiones) {
				RegionDto regionDto = convertToDto(region);
				list.add(regionDto);
			}
		}
		
		return list;
	}
	
	
	
	
	
	
	
	
	
	
	
	@Override
	public Region findByNombre(String nombre) throws Exception {
		Region region;
		
		region = regionRepository.findByNombre(nombre);
		if (null == region) {
			throw new Exception("No se encontro Region con el nombre: " + nombre);
		}
		
		return region;
	}

	@Override
	public Region findByNombreAndPais(String nombre, Long paisId) throws Exception {
		log.info("RegionServiceImpl.findByNombreAndPais.nombre {}", nombre);
		log.info("RegionServiceImpl.findByNombreAndPais.paisId {}", paisId);
		
		Region region;
		
		region = regionRepository.findByNombreAndPais(nombre, paisId);
		if (null == region) {
			throw new Exception("No se encontro Region con el nombre: " + nombre);
		}
		
		return region;
	}

	
	
	
	@Override
	public Region findById(Long regionId) throws Exception {
		
		Optional<Region> entidad = regionRepository.findById(regionId);
		Region region;
		
		if (entidad.isPresent()) {
			region = entidad.get();
		} else {
			throw new Exception(RECORD_NOT_FOUND_BY_ID);
		}

		return region;
	}
	
	
	/*@Override
	public Region store(RegionDto regionDto) throws Exception {
		
		Region entity = new Region();
		Date fechaActual = new Date();
		
		entity.setNombre(regionDto.getNombre().toUpperCase());
		entity.setAbreviatura(regionDto.getAbreviatura().toUpperCase());
		entity.setSubregion(regionDto.getSubregion());
		entity.setDescripcion(regionDto.getDescripcion());
		
		Long paisId = Long.parseLong(regionDto.getPaisId());
		Optional<Pais> entityPais = paisRepository.findById(paisId);
		if (!entityPais.isPresent()) {
			throw new Exception(RECORD_NOT_FOUND_BY_ID);
		}
		entity.setPais(entityPais.get());
		entity.setCreatedAt(fechaActual);
		entity.setUpdatedAt(fechaActual);
		regionRepository.save(entity);
		return entity;
	}*/
	
	
	
	/*@Override
	public Region update(RegionDto regionDto, Long regionId) throws Exception {
		Optional<Region> entity = regionRepository.findById(regionId);
		
		Region region;
		if (entity.isPresent()) {
			region = entity.get();
		} else {
			throw new Exception(RECORD_NOT_FOUND_BY_ID);
		}
		
		Date fechaActual = new Date();
		
		region.setNombre(regionDto.getNombre().toUpperCase());
		region.setAbreviatura(regionDto.getAbreviatura().toUpperCase());
		region.setSubregion(regionDto.getSubregion());
		region.setDescripcion(regionDto.getDescripcion());
		
		Long paisId = Long.parseLong(regionDto.getPaisId());
		Optional<Pais> entityPais = paisRepository.findById(paisId);
		if (!entityPais.isPresent()) {
			throw new Exception(RECORD_NOT_FOUND_BY_ID);
		}
		region.setPais(entityPais.get());
		
		region.setUpdatedAt(fechaActual);
		regionRepository.save(region);
		return region;
	}*/
	
	
	@Override
	public boolean deleteById(Long regionId) throws Exception {
		
		Optional<Region> entidad = regionRepository.findById(regionId);
		boolean bandera = false;
		
		if (entidad.isPresent()) {
			regionRepository.deleteById(regionId);
			bandera = true;
		} else {
			throw new Exception(RECORD_NOT_FOUND_BY_ID);
		}

		return bandera;
	}
	
	
	
}
