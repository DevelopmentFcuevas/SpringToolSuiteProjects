package com.mitocode.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.mitocode.repository.IPersonaRepo;

@Service
public class PersonaServiceImpl implements IPersonaService {

	//tener una instancia de la capa Repository(la capa de acceso a datos)
	@Autowired
	@Qualifier("persona1")//obtenemos la instancia del cualifier persona1
	private IPersonaRepo repo;
	
	@Override
	public void registrar(String nombre) {
		// TODO Auto-generated method stub
		repo.registrar(nombre);
	}

}
