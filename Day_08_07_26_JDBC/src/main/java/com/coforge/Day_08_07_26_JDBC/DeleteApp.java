package com.coforge.Day_08_07_26_JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DeleteApp {

	public static void main(String[] args) throws SQLException {
		// TODO Auto-generated method stub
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
        
        String query = "DELETE FROM employeesalary WHERE empid = ?";
        PreparedStatement ps = con.prepareStatement(query);
        
        ps.setInt(1, 110);
        
        int rows = ps.executeUpdate();
        
        if (rows > 0) {
            System.out.println("Record Deleted Successfully.");
        } else {
            System.out.println("Employee ID Not Found.");
        }
        
        ps.close();
        con.close();

	}

}
