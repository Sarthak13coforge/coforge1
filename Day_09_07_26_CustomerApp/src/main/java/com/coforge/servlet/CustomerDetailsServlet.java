package com.coforge.servlet;

//import java.beans.Statement;
import java.sql.Statement;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.coforge.model.Customer;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class CustomerDetailsServlet
 */
@WebServlet("/CustomerDetailsServlet")
public class CustomerDetailsServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    // create an init method for context param
	static Connection con=null;
	
	@Override
	public void init() throws ServletException {
		// TODO Auto-generated method stub
		super.init();
		ServletContext context = getServletContext();
				
		try {
			Class.forName(context.getInitParameter("driver"));
			
			con = DriverManager.getConnection(context.getInitParameter("url"),context.getInitParameter("uname"),
					context.getInitParameter("pwd"));
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
	}
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		ArrayList<Customer> customerList = new ArrayList<Customer>();
//
//	        customerList.add(new Customer(101, "Lokesh", "Noida"));
//	        customerList.add(new Customer(102, "Amit", "Delhi"));
//	        customerList.add(new Customer(103, "Rahul", "Mumbai"));
//	        customerList.add(new Customer(104, "Priya", "Pune"));
//	        customerList.add(new Customer(105, "Sneha", "Jaipur"));
//	        customerList.add(new Customer(106, "Rohit", "Lucknow"));
//	        customerList.add(new Customer(107, "Neha", "Bhopal"));
//	        customerList.add(new Customer(108, "Ankit", "Indore"));
//	        customerList.add(new Customer(109, "Karan", "Chandigarh"));
//	        customerList.add(new Customer(110, "Pooja", "Hyderabad"));
		String query="select * from customer";
		Statement st=null;
		ResultSet rs=null;
		
		 try {
			st = con.createStatement();
			rs =  st.executeQuery(query);
			while(rs.next()) {
				Customer c = new Customer();
				c.setCid(rs.getInt(1));
				c.setCname(rs.getString(2));
				c.setCity(rs.getString(3));
				customerList.add(c);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		 
		
		
		
//		Customer c= new Customer();
		
		
		 
	      request.setAttribute("customerList", customerList);
	        
	      RequestDispatcher rd= request.getRequestDispatcher("details.jsp");
	     
	      rd.forward(request, response);
	      
	    
	     
	      
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
