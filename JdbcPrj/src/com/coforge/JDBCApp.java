package com.coforge;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JDBCApp {

	 public static void main(String[] args) throws SQLException {

	        try {
	            Class.forName("com.mysql.cj.jdbc.Driver");
	            System.out.println("Driver Loaded Successfully");
	        } catch (ClassNotFoundException e) {
	            e.printStackTrace();
	        }
	        
	        String url = "jdbc:mysql://localhost:3306/empdb";
	        String uname= "root";
	        String pwd= "";
	        Connection con = DriverManager.getConnection(url,uname,pwd);
	        System.out.println("Connection done");

	    }

}
