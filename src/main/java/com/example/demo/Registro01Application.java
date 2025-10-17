package com.example.demo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;
@SpringBootApplication
public class Registro01Application{
	public static void main(String [] args) {
		SpringApplication.run(Registro01Application.class, args);
	}
	@Bean
	public ServletRegistrationBean<Numeros> miServletRegistration() {
	    return new ServletRegistrationBean<>(new Numeros(), "/NumerosA");
	}
}