package com.coforge.Day_08_07_26_JDBC;

import java.io.ObjectInputStream.GetField;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) throws SQLException {
    	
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
        
        // 3. create or use statement
        //  Statement - -  select statement
        //  PreparedStatement --- sql updation is going done (DML query)
        // CallableStatement---- procedure 
        String query = "select * from employeesalary";
        
        Statement statement = con.createStatement();
        
       ResultSet rs =  statement.executeQuery(query); 
       /// 1 2 is column no in table
       while(rs.next()) {
    	   System.out.println(rs.getInt(1) + " " + rs.getString(2) + " "+ rs.getString(3)+
    			   " "+ rs.getDouble(4) + " " + rs.getDate(5));
    	   
    	  
       }
        
        // 4. execute query 
        // execute update is used,  
        // executeQuery--- used by select (result is set of records),
        // executeUpdate -- DML(an integer is return)
        // execute -- boolean value return 
        
        
    }
}
	