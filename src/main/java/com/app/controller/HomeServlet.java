package com.app.controller;

import java.io.IOException;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.catalina.servlets.DefaultServlet;
@WebServlet("/**")
public class HomeServlet extends DefaultServlet{
	public void init(ServletConfig config) throws ServletException 
    {  System.out.println("top");
       
	     super.init(config);
	     System.out.println("This is Deefault");
       // ServletContext sc = getServletContext(); 
    }
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws IOException, ServletException 
	{
		// TODO Auto-generated method stub
		System.out.println("default geet");
		super.doGet(request, response);
	}

	

}
