package com.mitocode;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.mitocode.model.Usuario;
import com.mitocode.repo.IUsuarioRepo;

@SpringBootTest
class SpringBootvt09ApplicationTests {
	
	@Autowired
	private IUsuarioRepo repo;
	
	@Autowired
	private BCryptPasswordEncoder encoder;
	

	
	@Test
	//void contextLoads() {
	//}
	public void crearUsuarioTest() {
		
		Usuario us = new Usuario();
		
		us.setId(1);
		us.setNombre("mitoCode");
		us.setClave("741");
		Usuario retorno = repo.save(us);
		
		//us.setId(2);
		//us.setNombre("Code");
		//us.setClave("147");
		//Usuario retorno = repo.save(us);
		
		//us.setId(3);
		//us.setNombre("mito");
		//us.setClave(encoder.encode("123"));
		//Usuario retorno = repo.save(us);
		
		//us.setId(4);
		//us.setNombre("Codex");
		//us.setClave("123");
		//Usuario retorno = repo.save(us);
		
		assertTrue(retorno.getClave().equalsIgnoreCase(us.getClave()));
		
	}

}
