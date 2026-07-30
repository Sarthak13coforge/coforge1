package com.coforge.Day_07_07_26_Exceptions;

public class CalculatorApp  {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		CalculatorInterface ci = ()->{ // anonymouse function pointing by CI  in div
//			int a=30,b=6;
//			System.out.println(a/b);
//		};
//		ci.div();
		
		
//		CalculatorInterface ci1 = (int a,int b)->{ // anonymouse function pointing by CI  in div
//			return a+b;
//		};
		
//		OR
//		
//		CalculatorInterface ci1 = (int a,int b)->a+b;
//		
//		System.out.println(ci1.add(5, 6));
		
		
		
//		CalculatorInterface ci1 = ()->{
//			int a =20,b=3;
//			return a-b;
//		};
//
//		System.out.println(ci1.sub());
		
		
		CalculatorInterface ci1 = (int a,int b)->{
			
			System.out.println(a*b);
		};
		
		ci1.mul(8, 9);

	}

//	@Override
//	public int add(int a, int b) {
//		// TODO Auto-generated method stub
//		return a+b;
//	}

//	@Override
//	public int sub() {
//		// TODO Auto-generated method stub
//		int a=57,b=32;
//		return a-b;
//	}

//	@Override
//	public void mul(int a, int b) {
//		// TODO Auto-generated method stub
////		
//		System.out.println(a*b);
//	}
//
//	@Override
//	public void div() {
//		int a=30,b=6;
//		// TODO Auto-generated method stub
//		System.out.println(a/b);
////		return a/b;
}


