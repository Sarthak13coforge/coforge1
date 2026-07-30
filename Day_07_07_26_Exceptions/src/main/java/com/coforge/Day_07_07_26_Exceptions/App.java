package com.coforge.Day_07_07_26_Exceptions;

/**
 * Exception in java
 * 
 * 
 * handle the exception using try catch block
 * thorow and throws only thorw to jvm not handle
 * java .lang is exception
 * 
 * you can't write parten first then child bez parent can handle then no need of child 
 * runtimeexception --parent then airthemetic ---child not work
 * 
 * 
 * 
 * Finally block----
 * 
 * after catch block line of code is notrun
 * only one finallyis there
 * 
 *  final 
 *  finalize
 *  
 *  
 *  Assignment -- > 
 *  
 *  
 *  Throw -- throw the exception to its parent but not handle
 *  
 * 
 * 
 * 
 */
public class App {
	
	public static void div(int a,int b) {
		if(b==0) {
			throw new ArithmeticException();
		}
		else {
			System.out.println(a/b);
		}
	}
    public static void main(String[] args) {
//        int a=78,b=0,c=0,arr[]= {0,2,3,4,5};
//        
//        
//        
//        try {
////        	for(int i=0;i<=arr.length;i++) {
////
////            	c=a/arr[i];
////        	} 
////        	
//        	String s=null; // null pointer exception
//        	System.out.println(s.length());
//
//            
//        	
//        }
//        catch (NullPointerException e) {
//          //  System.out.println("NullPointerException caught");
//            e.printStackTrace();
//        }
//        catch (ArithmeticException e) { //mulyiple clatch block
//			// TODO: handle exception
//        	e.printStackTrace();
//		}
//        catch (ArrayIndexOutOfBoundsException e) {
//			// TODO: handle exception
//        	e.printStackTrace();
//		}
//        
//      
//        finally {
//        	System.out.println("After try catch"); 
//		}
    	
    	try {
    		div(5, 0);
    	}
    	catch (Exception e) {
			// TODO: handle exception
		}
//        
     //  div(5,0);
       System.out.println("progeam completed");
       
       
       
        
    }
}
