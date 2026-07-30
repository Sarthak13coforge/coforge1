package com.coforge;


import java.util.List;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;


import com.coforge.config.AppConfig;
import com.coforge.entities.Employee;
import com.coforge.service.EmployeeService;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
    	AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
    	
    	EmployeeService service = context.getBean(EmployeeService.class);
    	
    	
    	Employee em = new Employee();
    	em.setEname("lokeshsingh");
    	em.setSalary(0);
    	service.addEmployee(em);
    	
    	
    	
//    	List<Employee> empList = service.getAllEmployees();
//    	for(Employee e:empList) {
//    		System.out.println(e);
//    	}
    	
    	int id =103;
    	Employee emp = service.getEmployeeById(id);
    	System.out.println(emp);
    	
    	
    	Employee emp1 = new Employee(191,"astranout",42232);
    	service.updateEmployee(emp1);
    	System.out.println("update added");
    	
    	
    	
    	
    	List<Employee> empList = service.getAllEmployees();
    	for(Employee e:empList) {
    		System.out.println(e);
    	}
    	
    	
    }
}
