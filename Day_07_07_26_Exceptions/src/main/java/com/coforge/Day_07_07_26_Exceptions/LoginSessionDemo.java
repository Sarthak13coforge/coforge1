package com.coforge.Day_07_07_26_Exceptions;

import java.io.IOException;

public class LoginSessionDemo {

	public static void validate(String uname , String pwd) {
		
		if(uname.equals("Lokesh") && pwd.equals("12345")){

			try(LoginSession session= new LoginSession();) {
				session.login();
				session.accessPages();
				
			}
			catch (IOException e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		
		else {
			System.out.println("Invalid Credential no session ");
		}
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		try(LoginSession session= new LoginSession();) {
//			
//			session.login();
//			session.accessPages();
//			
//		} catch (IOException e) {
//			// TODO: handle exception
//			e.printStackTrace();
//		}
		
		String uname= "Lokesh", pwd= "12345";
		validate(uname,pwd);
		
	}

}
