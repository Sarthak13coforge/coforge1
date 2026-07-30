package com.coforge;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.coforge.entities.Employee;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
       
    	SessionFactory factory = new Configuration()
    			.configure("hibernate.cfg.xml")
    			.buildSessionFactory();
    	Session session = factory.openSession();
//    	
//    	Employee e1 = new Employee(123 ,"loeksh",56785);
//    	Transaction transaction = session.beginTransaction();
//    	session.save(e1);
//    	transaction.commit();
    	
    	
    	//add employee
    	Transaction transaction = session.beginTransaction();
//    	Employee e1 = new Employee();
//    	e1.setEname("god");
//    	e1.setSalary(4555565);
//    	
//    	
//    	session.persist(e1);
//    	transaction.commit();
    	
    	
    	//get all employee
    	List<Employee> empList = new ArrayList<Employee>();
    	empList=session.createSelectionQuery("from Employee",Employee.class).getResultList();
    	
    	for(Employee e:empList) {
    		System.out.println(e);
    	}
    	
    	
    	
    	
    	// get employee by id
    	int id = 11;
    	Employee getEmp=session.get(Employee.class,id);
    	
    	System.out.println("****************************");
    	if(getEmp!=null) {
        	System.out.println(getEmp);
    	}
    	else {
    		System.out.println("No employee with this id " + id);
    	}
    	
    	//delete by id
    	
//    	int id1 = 103;
//    	Employee getEmp1=session.get(Employee.class,id1);
//    	if (getEmp1 != null) {
//    	    session.remove(getEmp1);   // delete
//    	    System.out.println("Employee deleted successfully.");
//    	} else {
//    	    System.out.println("Employee not found.");
//    	}
//
//    	transaction.commit();
    	
    	
    	// update
    	
//    	Employee emp = session.get(Employee.class, 108);
//
//    	if (emp != null) {
//    	    emp.setEname("Lokesh");
//    	    emp.setSalary(75000.00);
//
//    	    transaction.commit();   // Hibernate automatically updates
//    	    System.out.println("Employee updated successfully.");
//    	} else {
//    	    System.out.println("Employee not found.");
//    	}
    	
    	
    	session.close();
    	factory.close();
    	
    }
}
