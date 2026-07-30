package com.coforge.Day_07_07_26_Exceptions;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class CheckedExceptionDemo {
	
	public static void readFile() throws FileNotFoundException {
		try (Scanner sc = new  Scanner(new File("data.txt"))){ // when we open scanner we nee dto close
			System.out.println(sc.nextLine());
		}
		catch (FileNotFoundException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
//		Scanner sc= new Scanner(f);
//		System.out.println(sc.nextLine());
//		sc.close();
	}
	
	public static void main(String[] args) throws FileNotFoundException  {
		// TODO Auto-generated method stub
		readFile();
		
		

	}
	

}
