package com.security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Configuration
@EnableWebSecurity
public class WebSecurityConfig extends WebSecurityConfigurerAdapter {

	//Necesario para evitar que la seguridad se aplique a los resources
    //como los CSS, imagenes y javascripts.
	//Evita que se aplique la Seguridad sobre estas carpetas...
    String[] resources = new String[]{"/include/**", "/css/**", "/icons/**", "/img/**", "/js/**", "/layer/**"};
    
    
    //Empezamos sobreescribiendo el Metodo "configure()" que es donde le decimos 
    //que es lo que asegure y que no.. y como queremos que lo asegure...
    @Override
    protected void configure(HttpSecurity http) throws Exception {
    	//http   
    	//le decimos a HTTP que vamos a configurar los Request, quienes estan 
    	//autorizados, quienes No.. y de que manera...
    	
    	//.permitAll()   
    	//todos los que tienen  ".permitAll()" despues, significa que cualquiera puede 
    	//acceder a esas URL's o a lo que esta anteriormente.
    	
    	//String[] resources    
    	//permitimos que se acceda a todo lo que tiene el array "resources[]".
    	
    	//todo lo que tenga: ["/", "/index"]   
    	//asi decimos que en la raiz o en el index, cualquiera pueda entrar.
    	
    	//todo lo que tenga: ["/admin"]   
    	//lo que indicamos es que todo lo que empiece por "/admin" tiene que 
    	//tener el rol de "ADMIN" obligatoriamente.
    	
    	//todo lo que tenga: ["/user"]    
    	//lo que indicamos es que todo lo que empiece por "user" tiene que 
    	//tener el rol de "USUARIO" obligatoriamente.
    	
    	
    	// .anyRequest() 
    	//indica que cualquier otro Request o cualquier otra URL que no sea 
    	//ninguna de las que se especifica anteriormente["/", "/index", "/admin", "/user"], 
    	//tienen que estar "autenticadas" obligatoriamente, osea se deben 
    	//loguear para poder visualizar en pantalla.
    	
    	
    	// .and()  
    	//Indica las siguientes partes a seguir configurando para la seguridad.
        
    	// .formLogin()
    	//indicamos que queremos configurar el formulario de Login.
    	
    	// .loginPage("/login")
    	//Aqui yo le digo que cuando la aplicacion necesite mostrar el 
    	//formulario de login, siempre me lleve a la URL: login
    	//Entonces que pasa? el(Spring) viene y mira en los Controladores
    	//o en los Mapeos(@RequestMapping) donde esta login y nos trae a la pagina index.
    	
    	// .defaultSuccesUrl("/menu")
    	//Si se loguea exitosamente, adonde lo debe llevar, en este caso 
    	//a la URL: "/menu"
    	
    	//.failureUrl("/login?error=true")
    	//Si hay error, y no hace login exitosamente, lo lleva al URL: /login
    	//y le agrega el parametro: error.
    	
    	//.usernameParameter("username"), .passwordParameter("password")
    	//nombre de los parametros. Debe ser igual que en el formulario.
    	
    	//.logout()
    	//Indicamos que queremos configurar otra parte de la seguridad.
    	
    	
    	http.authorizeRequests()
	        .antMatchers(resources).permitAll()   
	        .antMatchers("/","/index").permitAll()
	        .antMatchers("/admin*").access("hasRole('ADMIN')")
	        .antMatchers("/user*").access("hasRole('USER') or hasRole('ADMIN')")
                .anyRequest().authenticated()
                .and()
            .formLogin()
                .loginPage("/login")
                .permitAll()
                .defaultSuccessUrl("/menu")
                .failureUrl("/login?error=true")
                .usernameParameter("username")
                .passwordParameter("password")
                .and()
            .rememberMe()
            	.key("uniqueAndSecret")
            	.tokenValiditySeconds(60)
            	.rememberMeParameter("my-remember-me")
                .and()
            .logout()
                .permitAll()
                .deleteCookies("JSESSIONID")
                .logoutSuccessUrl("/login?logout");
        
    }
    
    
    BCryptPasswordEncoder bCryptPasswordEncoder;
    //Crea el encriptador de contraseñas	
    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
		bCryptPasswordEncoder = new BCryptPasswordEncoder(4);
		//El numero 4 representa que tan fuerte quieres la encriptacion.
		//Se puede en un rango entre 4 y 31. 
		//Si no pones un numero el programa utilizara uno aleatoriamente cada vez
		//que inicies la aplicacion, por lo cual tus contrasenas encriptadas no funcionaran bien
        return bCryptPasswordEncoder;
    }
    
    
    /*
    @Autowired
    UserDetailsServiceImpl userDetailsService;
	
    //Registra el service para usuarios y el encriptador de contrasena
    @Autowired
    public void configureGlobal(AuthenticationManagerBuilder auth) throws Exception { 
    	//Setting Service to find User in the database.
        //And Setting PassswordEncoder
        auth.userDetailsService(userDetailsService).passwordEncoder(passwordEncoder());     
    }
    */
    
}
