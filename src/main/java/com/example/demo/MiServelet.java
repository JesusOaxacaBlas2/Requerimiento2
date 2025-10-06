package com.example.demo;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(name = "miServlet",urlPatterns = "/hola")
public class MiServelet extends HttpServlet {
	
	public MiServelet() {
		
	}
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws 
    ServletException, IOException{
		
		String nombre = req.getParameter("nombre");
		String apellido = req.getParameter("apellido");
		String fechaNacimiento = req.getParameter("fecha");
		
		
		
		String parteNombre = nombre.substring(0,2);
		String parteApellido = apellido.substring(0,1);
		
		
		String[] parteFecha = fechaNacimiento.split("-");
		String dia = parteFecha[0];
		String mes = parteFecha[1];
		String año = parteFecha[2];
		
		String ultimoAño = año.substring(2,4);
		
		String contraseña = parteNombre + parteApellido + ultimoAño + mes + dia;
		
		
		resp.setContentType("text/html");
		PrintWriter writer = resp.getWriter();
		writer.print("<h1> Hola" + nombre + "</h1>");
		writer.print("<h1> Tu contraseña es: "+ contraseña + "</h1>");
		
	}
	
}
