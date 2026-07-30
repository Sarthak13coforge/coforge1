package com.coforge.Day_07_07_26_Exceptions;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import java.util.jar.Attributes.Name;

public class PrediacteApp {
	public static void main(String[] args) {
		
		Integer arr[] = {23,12,3,2,64,67,74,24,7,89,2,11};	
		List<Integer> list = Arrays.asList(arr);
		
		// predicate take a element and return some boolean value
		Predicate<Integer> predicate =(n)->n%2==0;
//		int n=45;
		
		for(Integer n: list) {
			if(predicate.test(n))
				System.out.println("Even " + n);
		}
		
		System.out.println("***********************************************");
		
		predicate = (n)->n>30;
		for(Integer n : list) {
			if(predicate.test(n)) {
				System.out.println(n);
			}
		}
		 
		// List of string or names and print only those names start with s 
		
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
		
		
		Predicate<String> predicate1 = (n) -> n.charAt(0) == 'S';
		predicate1 = (n)->n.charAt(0)=='S';
		for(String n : str) {
			if(predicate1.test(n)) {
				System.out.println(n);
			}
		}
		
		// filter on streams will take predicate as a parameters
		
		
		
		
			
	}
}
