package com.mitocode.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mitocode.beans.Marca;
import com.mitocode.dao.DAOMarca;

@Service
public class ServiceMarcaImpl implements ServiceMarca {

	@Autowired
	private DAOMarca daoMarca;
	
	@Override
	public void registrar(Marca marca) throws Exception {
		//esta accion o esta logica ya esta hecha en el @Repository:DAOMarcaImpl,por lo tanto
		//aqui vamos a hacer lo siguiente.. una inyeccion(Autowired)
		try {
			daoMarca.registrar(marca);
		}catch(Exception e) {
			throw e;
		}
		
	}

}

