package com.coforge.Day_06_07_26_CollectionsPrj;

import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;

/**
 * Linked List----
 */
public class App {
    public static void main(String[] args) {
     LinkedList<String> nameList = new LinkedList<String>();
     nameList.add("Lokesh");
     nameList.add("Ram");
     nameList.add("Lokesh");
//     nameList.add(null);
//     nameList.add(null);
     nameList.add("Priya");
//     System.out.println(nameList);
     
     
     System.out.println("***********************************");
     // add method
     nameList.addFirst("Pooja"); // addfirst return void value
     nameList.addLast("Keerti");
     
//     System.out.println(nameList);
     
     Iterator<String> itr = nameList.iterator(); // it point at the begin
     while(itr.hasNext()) {
    	 System.out.println(itr.next());
     }
     
     System.out.println("***********************************");
     
     itr = nameList.descendingIterator(); // it will go at the end it point to the end
     while(itr.hasNext()) {
    	 System.out.println(itr.next());
     }
     
     System.out.println("***********************************");
     
     System.out.println(nameList.element());
     
     System.out.println("***********************************");
     
     System.out.println(nameList.offer("Monali")); // offer always return true if element added 
     
     System.out.println(nameList);
     
     System.out.println("***********************************");
     
     System.out.println(nameList.offerFirst("kritika"));
     
     System.out.println(nameList);
     
     System.out.println("***********************************");
     
     System.out.println("Peek name or first name : "+ nameList.peek());
     
     System.out.println("***********************************");
     
     // System.out.println(nameList.reversed());
//     LinkedList<String> list = nameList.reversed(); //cahnge the version to 21
//     System.out.println(list);
     
     // on sorting no null values 
     System.out.println("***********************************");
     Collections.sort(nameList);
     System.out.println(nameList);
     
     
     
     
     
    }
}
