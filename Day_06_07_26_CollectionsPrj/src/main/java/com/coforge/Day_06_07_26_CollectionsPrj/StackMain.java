package com.coforge.Day_06_07_26_CollectionsPrj;

import java.util.Collections;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Stack;

public class StackMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// stack follow  LIFO last in first out
//		Stack<Integer> stack= new Stack<Integer>();
//		for(int i=1;i<=10;i++) {
//			stack.push((int)(Math.round(Math.random()*10))); // genrating random number used in otp
//		}
//		
//		System.out.println(stack);
//		System.out.println("*************************************");
//		
//		// search operation 
//		System.out.println(stack.search(9)); // position from the back side bex it is insert first
//		// it is not return the index
		
		// complete all the opertaions
		
		 Stack<Integer> stack = new Stack<>();

	        // ---------------- push() ----------------
	        stack.push(10);
	        stack.push(20);
	        stack.push(30);
	        stack.push(40);
	        stack.push(50);

	        System.out.println("Stack : " + stack);

	        // ---------------- peek() ----------------
	        System.out.println("Top Element : " + stack.peek());

	        // ---------------- pop() ----------------
	        System.out.println("Popped Element : " + stack.pop());
	        System.out.println("Stack After Pop : " + stack);

	        // ---------------- search() ----------------
	        System.out.println("Position of 20 : " + stack.search(20));
	        System.out.println("Position of 100 : " + stack.search(100));

	        // ---------------- empty() ----------------
	        System.out.println("Is Stack Empty : " + stack.empty());

	        // ---------------- size() ----------------
	        System.out.println("Size : " + stack.size());

	        // ---------------- capacity() ----------------
	        System.out.println("Capacity : " + stack.capacity());

	        // ---------------- add() ----------------
	        stack.add(60);
	        System.out.println("After add() : " + stack);

	        // ---------------- add(index, element) ----------------
	        stack.add(2, 99);
	        System.out.println("After add(index, element) : " + stack);

	        // ---------------- get() ----------------
	        System.out.println("Element at index 3 : " + stack.get(3));

	        // ---------------- set() ----------------
	        stack.set(1, 500);
	        System.out.println("After set() : " + stack);

	        // ---------------- contains() ----------------
	        System.out.println("Contains 99 : " + stack.contains(99));

	        // ---------------- indexOf() ----------------
	        System.out.println("Index of 99 : " + stack.indexOf(99));

	        // ---------------- lastIndexOf() ----------------
	        stack.push(99);
	        System.out.println("After duplicate 99 : " + stack);
	        System.out.println("Last Index of 99 : " + stack.lastIndexOf(99));

	        // ---------------- firstElement() ----------------
	        System.out.println("First Element : " + stack.firstElement());

	        // ---------------- lastElement() ----------------
	        System.out.println("Last Element : " + stack.lastElement());

	        // ---------------- Iterator ----------------
	        System.out.println("\nIterator");
	        Iterator<Integer> itr = stack.iterator();

	        while (itr.hasNext()) {
	            System.out.print(itr.next() + " ");
	        }

	        System.out.println();

	        // ---------------- ListIterator ----------------
	        System.out.println("\nListIterator");
	        ListIterator<Integer> listItr = stack.listIterator();

	        while (listItr.hasNext()) {
	            System.out.print(listItr.next() + " ");
	        }

	        System.out.println();

	        // ---------------- reverse ----------------
	        Collections.reverse(stack);
	        System.out.println("\nAfter Reverse : " + stack);

	        // ---------------- sort ----------------
	        Collections.sort(stack);
	        System.out.println("After Sort : " + stack);

	        // ---------------- remove(index) ----------------
	        stack.remove(2);
	        System.out.println("After remove(index) : " + stack);

	        // ---------------- remove(Object) ----------------
	        stack.remove(Integer.valueOf(99));
	        System.out.println("After remove(object) : " + stack);

	        // ---------------- clone ----------------
	        Stack<Integer> clone = (Stack<Integer>) stack.clone();
	        System.out.println("Cloned Stack : " + clone);

	        // ---------------- ensureCapacity ----------------
	        stack.ensureCapacity(20);
	        System.out.println("Capacity after ensureCapacity : " + stack.capacity());

	        // ---------------- trimToSize ----------------
	        stack.trimToSize();
	        System.out.println("Capacity after trimToSize : " + stack.capacity());

	        // ---------------- clear ----------------
	        Stack<Integer> temp = (Stack<Integer>) stack.clone();
	        temp.clear();
	        System.out.println("After clear() : " + temp);

	        // ---------------- isEmpty ----------------
	        System.out.println("Is temp empty : " + temp.isEmpty());

	        // ---------------- hashCode ----------------
	        System.out.println("HashCode : " + stack.hashCode());

	        // ---------------- equals ----------------
	        System.out.println("Stack equals Clone : " + stack.equals(clone));

	        // ---------------- toString ----------------
	        System.out.println("toString() : " + stack);
		 
		
		
		
		
	}

}
