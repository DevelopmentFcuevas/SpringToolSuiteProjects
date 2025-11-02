package com.mainumby.base.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mainumby.base.domain.Region;

@Repository
public interface RegionRepository extends JpaRepository<Region, Long> {
	
	Region findByNombre(String nombre);
	
	Region findByNombreAndPais(String nombre, Long paisId);
}
