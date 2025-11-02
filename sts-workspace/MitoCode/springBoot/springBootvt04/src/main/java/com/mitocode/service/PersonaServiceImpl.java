package com.mitocode.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mitocode.repository.IPersonaRepo;
import com.mitocode.repository.PersonaRepoImpl;

@Service
public class PersonaServiceImpl implements IPersonaService {

	//tener una instancia de la capa Repository(la capa de acceso a datos)
	@Autowired
	private IPersonaRepo repo;
	
	@Override
	public void registrar(String nombre) {
		// TODO Auto-generated method stub
		
		//Al agregar la Anotacion @Service, ya no necesito instanciar de esta manera
		//repo = new PersonaRepoImpl(); //es decir, tener una instancia
		repo.registrar(nombre);
	}

}
