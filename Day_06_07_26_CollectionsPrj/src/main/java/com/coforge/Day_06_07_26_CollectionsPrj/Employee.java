package com.coforge.Day_06_07_26_CollectionsPrj;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

//@AllArgsConstructor
//@NoArgsConstructor
//@Setter
//@Getter
//@ToString


// using of lombok not working


public class Employee implements Comparable<Employee> {
	private String ename;
	private int eid;
	private String city;
	private String dept;
	private int salary;
	
	public Employee() {
		super();
	}

	public Employee(String ename, int eid, String city, String dept, int salary) {
		super();
		this.ename = ename;
		this.eid = eid;
		this.city = city;
		this.dept = dept;
		this.salary = salary;
	}

	public String getEname() {
		return ename;
	}

	public void setEname(String ename) {
		this.ename = ename;
	}

	public int getEid() {
		return eid;
	}

	public void setEid(int eid) {
		this.eid = eid;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getDept() {
		return dept;
	}

	public void setDept(String dept) {
		this.dept = dept;
	}

	public int getSalary() {
		return salary;
	}

	public void setSalary(int salary) {
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "Employee [ename=" + ename + ", eid=" + eid + ", city=" + city + ", dept=" + dept + ", salary=" + salary
				+ "]";
	}

//	@Override
//	public int compareTo(Employee o) {
//		// TODO Auto-generated method stub
//		return this.getEname().compareTo(o.getEname());
//	}
	
	// sort based in dept which interenal sorting  on their names
	
	@Override
	public int compareTo(Employee o) {
		// TODO Auto-generated method stub
		return this.getDept().compareTo(o.getDept());
		
	}

}
