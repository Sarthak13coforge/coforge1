package com.coforge.Day_07_07_26_Exceptions;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

class Item{
	private int id;
	private String name;
	public Item() {
		super();
	}
	public Item(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	@Override
	public String toString() {
		return "item [id=" + id + ", name=" + name + "]";
	}
	
	
}


public class SupplierApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 // otop genttation
//			Supplier<Integer> supplier=()->(int)(Math.round(Math.random()*9000)+1000);
//			 
//			System.out.println(supplier.get());
			
//		
//		System.out.println((int)(Math.round(Math.random()*9000)+1000));
//		
//		
//		// suplier on local date taken
//		
//		Supplier<LocalDateTime> timeSupplier= ()->LocalDateTime.now();
//		System.out.println(timeSupplier.get());
//		
//		List<Item> itemList = new ArrayList<Item>();
//		itemList.add(new Item(3123,"Laptop"));
//		itemList.add(new Item(3313,"Mouse"));
//		itemList.add(new Item(3513,"Printer"));
//		itemList.add(new Item(3731,"PenDrive"));

		
		Supplier<Item> itemSupplier=()-> new Item(1212,"laptop");
		
		System.out.println(itemSupplier.get());
	//	System.out.println(()->new Item(4321,"bottle").get());
		
		
		
	}

}
