package com.coforge.Day_07_07_26_Exceptions;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class FunctionApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// Object as a value and a return value 2 things pass
		Function<Integer ,Integer> function=(n)->n*5;
		
		System.out.println(function.apply(12));
		
		System.out.println("***********************************************");
		System.out.println(" ");
		Integer arr[] = {23,12,3,2,64,67,74,24,7,89,2,11};	
		List<Integer> list = Arrays.asList(arr);
		for(Integer n:list) {
			System.out.println(function.apply(n));
		}
		System.out.println("***********************************************");
		System.out.println(" ");
		
		String str[] = {"Lokesh",
			    "Sachin",
			    "Saurabh",
			    "Shivam",
			    "Sneha",
			    "Simran",
			    "Sandeep",
			    "Suraj",
			    "Sakshi",
			    "Sonia",
			    "Rahul",
			    "Amit",
			    "Priya",
			    "Rohit",
			    "Neha",
			    "Ankit",
			    "Vikas",
			    "Karan",
			    "Pooja",
			    "Megha"};
		
		List<String> nameList = Arrays.asList(str);
		Function<String, String> function2 = (n)->n.toLowerCase();
		for(String name:nameList) {
			System.out.println(function2.apply(name));
		}
		
	}
	
	// map on streams will take function as a parameter

}
