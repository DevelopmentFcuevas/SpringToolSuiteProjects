package com.mitocode.repository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.mitocode.SpringBootvt05Application;

@Repository
public class PersonaRepoImpl implements IPersonaRepo {

	private static Logger LOG = LoggerFactory.getLogger(SpringBootvt05Application.class);
	
	@Override
	public void registrar(String nombre) {
		// TODO Auto-generated method stub
		LOG.info("SE REGISTRO A " + nombre);
	}

}
