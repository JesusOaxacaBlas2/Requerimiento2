package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;

import com.example.demo.MiServelet;

@SpringBootApplication
public class Aplication {

	public static void main(String[] args) {
		
		SpringApplication.run(Aplication.class, args);

	}
	@Bean
    public ServletRegistrationBean<MiServelet> servletRegistrationBean() {
        return new ServletRegistrationBean<>(new MiServelet(), "/hola");
		

}
}