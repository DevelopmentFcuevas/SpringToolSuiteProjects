package com.mitocode.beans;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import com.mitocode.interfaces.IEquipo;

//@Component
//@Repository
@Service
public class Barcelona implements IEquipo {

	@Override
	public String mostrar() {
		return "BARCELONA F.C.";
	}

}
