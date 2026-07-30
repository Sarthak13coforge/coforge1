package com.coforge.Day_06_07_26_CollectionsPrj;

import java.util.Enumeration;
import java.util.List;
import java.util.Vector;

public class VectorMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Vector<Integer> vector = new Vector<Integer>();
//		vector.add(10);
//		vector.add(30);
//		vector.add(78);
		
		for(int i=1;i<=10;i++) {
			vector.add(i);
		}
		
		System.out.println(vector);
		
		System.out.println(vector.capacity());
		
		System.out.println("****************************************");
		
		vector.add(11);
		System.out.println(vector.capacity()); // array list capacity is goinf to be increse by
		//half of its original capacity when initial capacity exausted
		// in vector its double
		System.out.println("****************************************");
		System.out.println(vector.isEmpty());
		
		System.out.println("****************************************");
		
		Enumeration<Integer> enumeration=vector.elements(); // refer the reference  create a enumaration
		while (enumeration.hasMoreElements()) {
			System.out.println(enumeration.nextElement()); // concurrent modifiacation not 
			//possible in enumaration like iterator
			
			// complete all opertaion on vectors
			
			
			Vector<Integer> v = new Vector<>();

	        // 1. add()
	        v.add(10);
	        v.add(20);
	        v.add(30);

	        // 2. add(index, element)
	        v.add(1, 15);

	        System.out.println(v);

	        // 3. addAll()
	        Vector<Integer> v2 = new Vector<>();
	        v2.add(100);
	        v2.add(200);

	        v.addAll(v2);

	        // 4. get()
	        System.out.println(v.get(2));

	        // 5. set()
	        v.set(1, 50);
	        System.out.println(v);

	        // 6. remove(index)
	        v.remove(2);

	        // 7. remove(object)
	        v.remove(Integer.valueOf(100));

	        // 8. contains()
	        System.out.println(v.contains(20));

	        // 9. indexOf()
	        System.out.println(v.indexOf(20));

	        // 10. lastIndexOf()
	        System.out.println(v.lastIndexOf(200));

	        // 11. size()
	        System.out.println(v.size());

	        // 12. capacity()
	        System.out.println(v.capacity());

	        // 13. firstElement()
	        System.out.println(v.firstElement());

	        // 14. lastElement()
	        System.out.println(v.lastElement());

	        // 15. insertElementAt()
	        v.insertElementAt(999,2);

	        // 16. removeElement()
	        v.removeElement(50);

	        // 17. removeElementAt()
	        v.removeElementAt(0);

	        // 18. clear()
	        v.clear();

	        // 19. isEmpty()
	        System.out.println(v.isEmpty());
			
		}
		
	}

}
