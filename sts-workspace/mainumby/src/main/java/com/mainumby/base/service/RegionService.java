package com.mainumby.base.service;

import java.util.List;

import com.mainumby.base.domain.Region;
import com.mainumby.base.dto.RegionDto;

public interface RegionService {
	
	public RegionDto convertToDto(Object entity);
	
	public Region convertToEntity(RegionDto dto);
	
	List<RegionDto> findAll() throws Exception;
	
	
	
	
	
	
	Region findByNombre(String nombre) throws Exception;
	
	Region findByNombreAndPais(String nombre, Long paisId) throws Exception;
	
	
	
	/*Region store(RegionDto regionDto) throws Exception;*/
	
	/*Region update(RegionDto regionDto, Long regionId) throws Exception;*/
	
	Region findById(Long regionId) throws Exception;
	
	boolean deleteById(Long regionId) throws Exception;
	
}
