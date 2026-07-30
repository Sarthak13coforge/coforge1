package com.coforge.Day_08_07_26_JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;


public class InsertApp {

	public static void main(String[] args) throws SQLException {
		// TODO Auto-generated method stub
		// 1. Load the driver
    	try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver Loaded Successfully");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        // 2. establish connection
    	//empdb is databse it should be there 
        String url = "jdbc:mysql://localhost:3306/empdb";
        String uname= "root";
        String pwd= "root";
        Connection con = DriverManager.getConnection(url,uname,pwd);
        System.out.println("Connection done");
        // 5 column so 5 placeholders
        
        String query= "INSERT INTO employeesalary VALUES (?, ?, ?, ?, ?)";
        
        PreparedStatement ps =con.prepareStatement(query);
        ps.setInt(1, 1211);
        ps.setString(2, "aaaaa");
        ps.setString(3, "HR");
        ps.setDouble(4, 31212.12);
        ps.setDate(5, java.sql.Date.valueOf(LocalDate.now()));
       // pre compiled statement
        // your query i going to return the placeholders
        
        ps.executeUpdate();
        
        System.out.println("insetion successfull");
        

	}

}
