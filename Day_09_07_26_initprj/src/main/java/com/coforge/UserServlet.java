package com.coforge;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class UserServlet
 */
@WebServlet("/UserServlet")
public class UserServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
//	String url;
//	String userName;
//	String pwd;

    @Override
    	public void init() throws ServletException {
    		
    		super.init();
//    		url=getInitParameter("url");
//    		userName=getInitParameter("username");
//    		pwd=getInitParameter("password");
    		
    		
    	}
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
	
		PrintWriter out = response.getWriter();
		ServletContext context = getServletContext();
		String url =context.getInitParameter("url");
		String userName = context.getInitParameter("username");
		String pwd= context.getInitParameter("password");
		
		
		
		out.println("<h1>lokesh user servlet here</h1>");
		
		out.println("<h2>mysql db configuration");
		out.println("<h2>mysql url : "+ url);
		out.println("<h2>mysql userName : "+ userName);
		out.println("<h2>mysql password : "+ pwd);
		out.println("</h2>");
		
		out.close();
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
