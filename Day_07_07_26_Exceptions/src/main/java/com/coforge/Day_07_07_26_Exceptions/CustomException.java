package com.coforge.Day_07_07_26_Exceptions;

public class CustomException {

	public static void main(String[] args) throws AgeNotSufficentException {
		// TODO Auto-generated method stub
		Person p=new Person("lokesh",44,"Pune");
		if(p.getAge()<18) {
			throw new AgeNotSufficentException("Person age is not met");
		}
		else {
			System.out.println("Person "+ p.getAge());
		}
	}

}
