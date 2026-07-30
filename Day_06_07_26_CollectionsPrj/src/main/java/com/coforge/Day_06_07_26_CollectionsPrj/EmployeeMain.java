package com.coforge.Day_06_07_26_CollectionsPrj;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;

public class EmployeeMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 LinkedList<Employee> employees = new LinkedList<>();

		 LinkedList<Employee> employeeList = new LinkedList<>();

	        employeeList.add(new Employee("John",101,"Delhi","IT",50000));
	        employeeList.add(new Employee("Amit",102,"Mumbai","HR",45000));
	        employeeList.add(new Employee("Rahul",103,"Pune","IT",55000));
	        employeeList.add(new Employee("Priya",104,"Delhi","Finance",60000));
	        employeeList.add(new Employee("Neha",105,"Noida","HR",48000));
	        employeeList.add(new Employee("Ravi",106,"Chennai","IT",52000));
	        employeeList.add(new Employee("Kiran",107,"Hyderabad","Finance",70000));
	        employeeList.add(new Employee("Sneha",108,"Mumbai","IT",65000));
	        employeeList.add(new Employee("Vikas",109,"Delhi","Admin",40000));
	        employeeList.add(new Employee("Pooja",110,"Pune","HR",50000));

	        // Duplicate data
	        employeeList.add(new Employee("John",101,"Delhi","IT",50000));
	        employeeList.add(new Employee("Amit",102,"Mumbai","HR",45000));
	        employeeList.add(new Employee("Rahul",103,"Pune","IT",55000));
	        employeeList.add(new Employee("Priya",104,"Delhi","Finance",60000));
	        employeeList.add(new Employee("Neha",105,"Noida","HR",48000));

	        employeeList.add(new Employee("Ankit",111,"Lucknow","IT",53000));
	        employeeList.add(new Employee("Riya",112,"Delhi","Admin",42000));
	        employeeList.add(new Employee("Mohit",113,"Jaipur","Finance",58000));
	        employeeList.add(new Employee("Suman",114,"Mumbai","HR",47000));
	        employeeList.add(new Employee("Deepak",115,"Noida","IT",62000));

//	        employeeList.forEach(System.out::println);
		
	        // sorting in linklist
	        
//	        Collections.sort(employeeList);
//	        
//	        System.out.println("**************************************");
//	        employeeList.forEach(System.out::println);
	        
	        
	        // sort based in dept which interenal sorting  on their names for this use comparator not comaprable
	        // multiple sort is not possible in comparable 
	        
	        // find highest salary in dept with name
	        
//	        System.out.println("**************************************");
//// city first then dept 
//	        employeeList.sort(new CityComparator()
//	        		.thenComparing(new DepartmentComaprator())
//	        		.thenComparing(new SalaryComparator()));
//	        employeeList.forEach(System.out::println);
	        
	        
	        // it is hashset
	        
	        LinkedHashSet<Employee> employeeSet = new LinkedHashSet<>(employeeList);
	        employeeSet.forEach(System.out::println);
	      //  System.out.println(employeeSet);
	        
	      // sorting in linked hash set
	        
	        // we can't apply dirct sort methid either set need to be converted to list or tree set
	        
	        System.out.println("***********************************");
	        // convert it into list then sort
	        
	        List<Employee> empList =new ArrayList(employeeSet);
	        
	        Collections.sort(empList);
	        empList.forEach(System.out::println);
	        
	        // complete all hashset and linked hashset
	        
	        
	}
	
	

}
