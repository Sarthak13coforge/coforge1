package com.coforge.Day_07_07_26_Exceptions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class ConsumerApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Integer arr[] = {1,2,3,4,5,6,7,7,8};
//		ArrayList<Integer> list = new ArrayList<> (Arrays.asList(arr));
		
		List<Integer> list = Arrays.asList(arr);
		
//		list.forEach(i->System.out.println(i));
		
//		Consumer<Integer> consumer = (ele)-> System.out.println(ele);
//		consumer.accept(25);
		
//		list.forEach(consumer);
		list.forEach((ele)-> System.out.println(ele));

	}

}
