package com.mainumby.base.controller;

import java.util.List;

import javax.validation.Valid;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mainumby.base.domain.Region;
import com.mainumby.base.dto.RegionDto;
import com.mainumby.base.service.RegionService;

@RestController
@RequestMapping("/api/regiones")
public class RegionController {
	
	@Autowired
	private RegionService regionService;
	
	private static final Logger log = LoggerFactory.getLogger(RegionController.class);
	
	/**
     * Display a listing of the resource.
     *
     * @param
     * @return ResponseEntity
     */
    @GetMapping(path = "/", produces = "application/json")
    public ResponseEntity index() {
    	try {
    		//List<Region> regiones = regionService.findAll();
        	//return ResponseEntity.ok(regiones);
        	List<RegionDto> regiones = regionService.findAll();
        	return ResponseEntity.ok(regiones);
		} catch (Exception e) {
			log.error("Error en la Clase 'RegionController', en el método index(), ERROR: {}", e.getMessage());
			e.printStackTrace();
			return new ResponseEntity(e.getMessage(), HttpStatus.BAD_REQUEST);
		}
    }
    
    
    @GetMapping(path = "/findByNombre/{regionNombre}", produces = "application/json")
    public ResponseEntity findByNombre(@PathVariable String regionNombre) {
    	
    	if (null == regionNombre || regionNombre.isEmpty()) {
    		log.error("Error en la Clase 'RegionController', en el método findByNombre(), el valor regionNombre esta vacio");
    		return new ResponseEntity("Es necesario enviar el regionNombre en la petición", HttpStatus.BAD_REQUEST);
		}
    	
    	try {
    		Region region = regionService.findByNombre(regionNombre);
        	return ResponseEntity.ok(region);
		} catch (Exception e) {
			log.error("Error en la Clase 'RegionController', en el método findByNombre(), ERROR: {}", e.getMessage());
			e.printStackTrace();
			return new ResponseEntity(e.getMessage(), HttpStatus.BAD_REQUEST);
		}
    }
    
    
    
    @GetMapping(path = "/findByNombreAndPais/{regionNombre}/{paisId}", produces = "application/json")
    public ResponseEntity findByNombreAndPais(@PathVariable String regionNombre, @PathVariable Long paisId) {
    	log.info("RegionController.findByNombreAndPais.regionNombre {}", regionNombre);
    	log.info("RegionController.findByNombreAndPais.paisId {}", paisId);
    	
    	if (null == regionNombre || regionNombre.isEmpty()) {
    		log.error("Error en la Clase 'RegionController', en el método findByNombreAndPais(), el valor regionNombre esta vacio");
    		return new ResponseEntity("Es necesario enviar el regionNombre en la petición", HttpStatus.BAD_REQUEST);
		}
    	
    	if (null == paisId) {
    		log.error("Error en la Clase 'RegionController', en el método findByNombreAndPais(), el valor paisId esta vacio");
    		return new ResponseEntity("Es necesario enviar el paisId en la petición", HttpStatus.BAD_REQUEST);
		}
    	
    	try {
    		Region region = regionService.findByNombreAndPais(regionNombre, paisId);
        	return ResponseEntity.ok(region);
		} catch (Exception e) {
			log.error("Error en la Clase 'RegionController', en el método findByNombreAndPais(), ERROR: {}", e.getMessage());
			e.printStackTrace();
			return new ResponseEntity(e.getMessage(), HttpStatus.BAD_REQUEST);
		}
    }
    
    
    /**
     * Display the specified resource.
     *
     * @param  Long  regionId
     * @return ResponseEntity
     */
    @GetMapping(path = "/show/{regionId}", produces = "application/json")
    public ResponseEntity show(@PathVariable Long regionId) {
    	
    	if (null == regionId) {
    		log.error("Error en la Clase 'RegionController', en el método show(), el valor ID es nulo");
    		return new ResponseEntity("Es necesario enviar el ID en la petición", HttpStatus.BAD_REQUEST);
		}
    	
    	try {
    		Region region = regionService.findById(regionId);
        	return ResponseEntity.ok(region);
		} catch (Exception e) {
			log.error("Error en la Clase 'RegionController', en el método show(), ERROR: {}", e.getMessage());
			e.printStackTrace();
			return new ResponseEntity(e.getMessage(), HttpStatus.BAD_REQUEST);
		}
    }
    
    
    /**
     * Store a newly created resource in storage.
     *
     * @param  RegionDto regionDto
     * @return ResponseEntity
     */
    /*@PostMapping(path = "/create", produces = "application/json")
    public ResponseEntity create(@Valid @RequestBody RegionDto regionDto, BindingResult result) {
    	
    	if (result.hasErrors()) {
    		log.error("Error en la Clase 'RegionController', en el método create(), Validacion de campos: {}", result.getFieldErrors());
    		return new ResponseEntity("Error al Validar Campos ", HttpStatus.BAD_REQUEST);
		}
    	
    	try {
			Region entity = regionService.store(regionDto);
			return ResponseEntity.ok(entity);
		} catch (Exception e) {
			log.error("Error en la Clase 'RegionController', en el método create(), ERROR: {}", e.getMessage());
			e.printStackTrace();
			return new ResponseEntity(e.getMessage(), HttpStatus.BAD_REQUEST);
		}
    }*/
    
    
    
    /**
     * Update the specified resource in storage.
     *
     * @param  Long  regionId
     * @return ResponseEntity
     */
    /*@PutMapping(path = "/edit/{regionId}", produces = "application/json")
    public ResponseEntity edit(@Valid @RequestBody RegionDto regionDto, @PathVariable Long regionId, BindingResult result) {
    	
    	if (result.hasErrors()) {
    		log.error("Error en la Clase 'RegionController', en el método edit(), Validacion de campos: {}", result.getFieldErrors());
    		return new ResponseEntity("Error al Validar Campos ", HttpStatus.BAD_REQUEST);
		}
    	
    	if (null == regionId) {
    		log.error("Error en la Clase 'RegionController', en el método edit(), el valor ID es nulo");
    		return new ResponseEntity("Es necesario enviar el ID en la petición", HttpStatus.BAD_REQUEST);
		}
    	
    	
    	try {
    		Region region = regionService.update(regionDto, regionId);
    	    return ResponseEntity.ok(region);
		} catch (Exception e) {
			log.error("Error en la Clase 'RegionController', en el método edit(), ERROR: {}", e.getMessage());
			e.printStackTrace();
			return new ResponseEntity(e.getMessage(), HttpStatus.BAD_REQUEST);
		}
    }*/
    
    
    /**
     * Remove the specified resource from storage.
     *
     * @param  Long  paisId
     * @return ResponseEntity
     */
    @GetMapping(path = "/destroy/{regionId}")
    public ResponseEntity destroy(@PathVariable Long regionId) {
    	
    	if (null == regionId) {
    		log.error("Error en la Clase 'RegionController', en el método destroy(), el valor ID es nulo");
    		return new ResponseEntity("Es necesario enviar el ID en la petición", HttpStatus.BAD_REQUEST);
		}
    	
    	try {
    		boolean bandera = regionService.deleteById(regionId);
        	return ResponseEntity.ok(bandera);
		} catch (Exception e) {
			log.error("Error en la Clase 'RegionController', en el método destroy(), ERROR: {}", e.getMessage());
			e.printStackTrace();
			return new ResponseEntity(e.getMessage(), HttpStatus.BAD_REQUEST);
		}
    }
    
    
}
