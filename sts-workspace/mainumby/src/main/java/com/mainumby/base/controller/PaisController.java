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

import com.mainumby.base.dto.PaisDto;
import com.mainumby.base.exception.InvalidDataException;
import com.mainumby.base.service.PaisService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;


@RestController
@RequestMapping("/api/paises")
/*@ApiOperation(notes = "HOLA LLOOO", value = "ALGO EN LA PANTALLA")*/
@Tag(name = "message", description = "the message API")
public class PaisController {
	
	@Autowired
	private PaisService paisService;
	
	private static final Logger log = LoggerFactory.getLogger(PaisController.class);
	
	
	
	
	
	
	/*@ApiOperation(value = "Obtiene la lista de Paises", notes = "Devuelve la lista de Paises")
	@ApiResponses(value = {
			  @ApiResponse(code = 200, message = "La lista obtenida exitosamente"),
			  @ApiResponse(code = 404, message = "Not found - No se encontro ningun listado")
			})*/
	@Operation(summary = "Get a book by its id", description = "aaa")
	/*@Operation(summary = "Get a message by id", description = "Return a message", responses = {
			@ApiResponse(responseCode = "200", description = "Successful operation", content = @Content(schema = @Schema(implementation = Message.class))),
			@ApiResponse(responseCode = "400", description = "Invalid id supplied"),
			@ApiResponse(responseCode = "404", description = "Message not found") 
			}
		)*/
	@GetMapping(path = "/", produces = "application/json")
    public ResponseEntity<List<PaisDto>> index() {
    	
		try {
    		List<PaisDto> paises = paisService.findAll();
    		return new ResponseEntity(paises, HttpStatus.OK);
		} catch (Exception e) {
			log.error("Error en la Clase 'PaisController', en el método index(), ERROR: {}", e.getMessage());
			e.printStackTrace();
			return new ResponseEntity(e.getMessage(), HttpStatus.BAD_REQUEST);
		}
		
    }
    
    
	
	
	
	
	
	/**
     * Store a newly created resource in storage.
     *
     * @param  Request  $request
     * @return ResponseEntity
     */
    @PostMapping(path = "/create", produces = "application/json")
    public ResponseEntity<String> create(@RequestBody @Valid PaisDto paisDto, BindingResult result) {
    	////Las validaciones de campos obligatorios se hacen desde el 'ApplicationExceptionHandler'
    	
    	if (result.hasErrors()) {
  		  throw new InvalidDataException(result);
  		}
    	
    	try {
    		PaisDto dto = paisService.store(paisDto);
    		return new ResponseEntity(dto, HttpStatus.CREATED);
		} catch (Exception e) {
			log.error("Error en la Clase 'PaisController', en el método create(), ERROR: {}", e.getMessage());
			e.printStackTrace();
			return new ResponseEntity(e.getMessage(), HttpStatus.BAD_REQUEST);
		}
    }
    
    /**
     * Display the specified resource.
     *
     * @param  Long  paisId
     * @return ResponseEntity
     */
    @GetMapping(path = "/show/{paisId}", produces = "application/json")
    public ResponseEntity<String> show(@PathVariable(required = true) Long paisId) {
    	
    	if (paisId == null || paisId <= 0) {
    		log.error("Error en la Clase 'PaisController', en el método show(), el valor ID es nulo");
    		return new ResponseEntity("Es necesario enviar el ID en la petición", HttpStatus.BAD_REQUEST);
		}
    	
    	try {
        	PaisDto paisDto = paisService.findById(paisId);
        	return new ResponseEntity(paisDto, HttpStatus.OK);
		} catch (Exception e) {
			log.error("Error en la Clase 'PaisController', en el método show(), ERROR: {}", e.getMessage());
			e.printStackTrace();
			return new ResponseEntity(e.getMessage(), HttpStatus.BAD_REQUEST);
		}
    }
    
    /**
     * Update the specified resource in storage.
     *
     * @param  Long  $id
     * @return ResponseEntity
     */
    @PutMapping(path = "/edit/{paisId}", produces = "application/json")
    public ResponseEntity<String> edit(@RequestBody @Valid PaisDto paisDto, @PathVariable(required = true) Long paisId) {
    	
    	if (paisId == null || paisId <= 0) {
    		log.error("Error en la Clase 'PaisController', en el método edit(), el valor ID es nulo");
    		return new ResponseEntity("Es necesario enviar el ID en la petición", HttpStatus.BAD_REQUEST);
		}
    	
    	try {
    		
    	    
    	    PaisDto dto = paisService.update(paisDto, paisId);
    	    return new ResponseEntity(dto, HttpStatus.OK);
		} catch (Exception e) {
			log.error("Error en la Clase 'PaisController', en el método edit(), ERROR: {}", e.getMessage());
			e.printStackTrace();
			return new ResponseEntity(e.getMessage(), HttpStatus.BAD_REQUEST);
		}
    }
    
    
    /**
     * Remove the specified resource from storage.
     *
     * @param  Long  paisId
     * @return ResponseEntity
     */
    @GetMapping(path = "/destroy/{paisId}")
    public ResponseEntity<String> destroy(@PathVariable(required = true) Long paisId) {
    	
    	if (paisId == null || paisId <= 0) {
    		log.error("Error en la Clase 'PaisController', en el método destroy(), el valor ID es nulo");
    		return new ResponseEntity("Es necesario enviar el ID en la petición", HttpStatus.BAD_REQUEST);
		}
    	
    	try {
    		boolean bandera = paisService.deleteById(paisId);
        	return new ResponseEntity(bandera, HttpStatus.OK);
		} catch (Exception e) {
			log.error("Error en la Clase 'PaisController', en el método destroy(), ERROR: {}", e.getMessage());
			e.printStackTrace();
			return new ResponseEntity(e.getMessage(), HttpStatus.BAD_REQUEST);
		}
    }
    
    
    
    /**
     * Display the specified resource.
     *
     * @param  String  paisNombre
     * @return ResponseEntity
     */
    @GetMapping(path = "/findByNombre/{paisNombre}", produces = "application/json")
    public ResponseEntity<String> findByNombre(@PathVariable(required = true) String paisNombre) {
    	
    	if (paisNombre == null || paisNombre.isEmpty()  || paisNombre.isBlank()) {
    		log.error("Error en la Clase 'PaisController', en el método findByNombre(), el valor paisNombre esta vacio");
    		return new ResponseEntity("Es necesario enviar el paisNombre en la petición", HttpStatus.BAD_REQUEST);
		}
    	
    	try {
        	PaisDto paisDto = paisService.findByNombre(paisNombre);
        	return new ResponseEntity(paisDto, HttpStatus.OK);
		} catch (Exception e) {
			log.error("Error en la Clase 'PaisController', en el método findByNombre(), ERROR: {}", e.getMessage());
			e.printStackTrace();
			return new ResponseEntity(e.getMessage(), HttpStatus.BAD_REQUEST);
		}
    }
}
