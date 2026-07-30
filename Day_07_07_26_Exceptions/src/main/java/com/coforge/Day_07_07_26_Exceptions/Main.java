package com.coforge.Day_07_07_26_Exceptions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.function.Consumer;

@FunctionalInterface
interface Hello{
	public void sayHello();
}


public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Hello h = ()->{
			System.out.println("Hwllo i am ");
		};
		
		h.sayHello();
		
		
		
		
	}

}
