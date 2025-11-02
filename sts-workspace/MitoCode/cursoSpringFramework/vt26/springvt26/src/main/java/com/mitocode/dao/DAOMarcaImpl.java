package com.mitocode.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.mitocode.beans.Marca;

//a esta capa se la conoce con el nombre de Repository, entonces la nombramos con el estereotipo "@Repository"
@Repository
public class DAOMarcaImpl implements DAOMarca{
	
	//- Spring va a inyectar de manera automatica el "DataSource", para ya nosotros No estar haciendo
	//la conexion las veces que necesitamos entrar a la BD.
	//Para que esto sea reconocido hay que indicarle la palabra o Anotacion: @Autowired
	//- Sino usamos "@Autowired" tenemos que definir un bean en el archivo XML, con el nombre DAOMarcaImpl
	//que implemente esa clase.
	@Autowired
	private DataSource dataSource;
	
	@Override
	public void registrar(Marca marca) throws Exception {
		/*Si nosotros no utilizaramos Spring, aquí tendriamos que haber definido:
		String sql(el SQL)
		cadena(la cadena de conexión)
		usuario, password,
		preparedStatement(y luego cerrar la conexión y todo eso...)*/
		
		//definimos un bloque try/catch para hacer la logica de conexion a la BD.
		String sql = "INSERT INTO marca(id,nombre) VALUES(?,?)";
		Connection con = null;
		
		try {
			//- Si yo No hago @Autowired, esta esperando una inicializacion, pero la inicializacion, osea
			//la instancia ha sido ya hecha por "Spring" cuando se lee el archivo de configuraciones XML.
			//- en el archivo bean.xml, se crea una instancia y como usamos "@Autowired" practicamente
			//la inyeccion es de manera automatica, y alli ya tengo los valores de mi conexion.
			con = dataSource.getConnection();
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, marca.getId());
			ps.setString(2, marca.getNombre());
			ps.executeUpdate();
			ps.close();
		}catch(Exception e) {
			throw e;
		}finally {
			if(con != null) {
				con.close();
			}
		}
		
	}

}
