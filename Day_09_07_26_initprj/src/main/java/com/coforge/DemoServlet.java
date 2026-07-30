package com.coforge;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class DemoServlet
 */
//@WebServlet("/DemoServlet")
public class DemoServlet extends HttpServlet {
//	String url;
//	String userName;
//	String pwd;
	private static final long serialVersionUID = 1L;
	
	@Override
	public void init() throws ServletException {
		// TODO Auto-generated method stub
		super.init();
//		url=getInitParameter("url");
//		userName=getInitParameter("username");
//		pwd=getInitParameter("password");
		
		//use context paramters to get the values
		
	}
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
//		response.getWriter().append("Served at: ").append(request.getContextPath());
		PrintWriter out = response.getWriter();
		
		// servlet context related
		
		ServletContext context = getServletContext();
		String url =context.getInitParameter("url");
		String userName = context.getInitParameter("username");
		String pwd= context.getInitParameter("password");
		
		ServletConfig config=getServletConfig();
		
		String servletName = config.getInitParameter("servletName");
		
		
		
		
		out.println("<h1>" + servletName + "</h1>");
//		out.println("<h1>lokesh demo servlet here</h1>");
		
		out.println("<h2>mysql db configuration");
		out.println("<h2>mysql url : "+ url);
		out.println("<h2>mysql userName : "+ userName);
		out.println("<h2>mysql password : "+ pwd);
		out.println("</h2>");
		
		out.close();
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
