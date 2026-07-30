package com.coforge;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class LoginServlet
 */
@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LoginServlet() {
        super();
//         TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
//		response.getWriter().append("Served at: ").append(request.getContextPath());
		PrintWriter out = response.getWriter();
			
		
		String uname = request.getParameter("username"); // here the parameteer is thatnaem u give in login.jsp
		String pwd = request.getParameter("password");
		System.out.println(uname);
		
		 // here we have to provide the path the path u want to go
		RequestDispatcher rd = request.getRequestDispatcher("welcome.jsp");
		if(uname.equals("lokesh") && pwd.equals("123")) {
//			out.println("Login Successfull");
			request.setAttribute("uname", uname);
	// this is for welocom.jsp variable		//   variable form the servlet in which i store the value
										
			rd.forward(request, response);
		}
		else {
//			out.println("Login Failed , Invalid Crenditials");
			rd =request.getRequestDispatcher("error.jsp");
			rd.forward(request, response);
		}
		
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
