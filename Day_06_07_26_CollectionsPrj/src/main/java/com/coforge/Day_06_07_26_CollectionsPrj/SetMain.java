package com.coforge.Day_06_07_26_CollectionsPrj;

import java.util.HashSet;
import java.util.Iterator;
public class SetMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		HashSet<Integer> hset= new HashSet<Integer>();
//		hset.add(67);
//		hset.add(45);
//		hset.add(1);
//		hset.add(89);
//		hset.add(12);
//		hset.add(10);
//		// duplicate not done it will skip is it is already present and no isertion order
//		hset.add(89);
//	//	hset.add(null); // only one null value is there
//		hset.add(12);
//		hset.add(10);
//		
//		System.out.println(hset);
//		
//		// do all operations
//		
//		System.out.println("************************************");
//		HashSet<Integer> hset1= new HashSet<Integer>();
//		hset1.add(7);
//		hset1.add(55);
//		hset1.add(6);
//		hset1.add(79);
//		hset1.add(22);
//		hset1.add(17);
//		hset1.add(12);
//		hset1.add(1);
//		
//		
//		System.out.println(hset1);
//		// intersection of 2 hset common elements of both the set
//		
//		hset.retainAll(hset1);
//		//hset willl modify
//		System.out.println(hset);
//		
//		//
//		System.out.println("************************************");
//		Object[] obj = hset.toArray();
//		
//		
//		for(Object i:obj) {
//			System.out.println(i);
//		}
//		
//		System.out.println("************************************");
//		Integer[] arr =  hset.toArray(new Integer[0]);
//		
//		for(Integer i:arr) {
//			System.out.println(i);
//		}
		
		
		// all operations
		
		HashSet<String> set = new HashSet<>();

        // ---------------- add() ----------------
        set.add("Lokesh");
        set.add("Pooja");
        set.add("Aniket");
        set.add("Karan");
        set.add("Amit");

        // Duplicate element (will not be added)
        set.add("Aniket");

        // null is allowed (only one)
        set.add(null);
        set.add(null);

        System.out.println("HashSet : " + set);

        // ---------------- size() ----------------
        System.out.println("Size : " + set.size());

        // ---------------- contains() ----------------
        System.out.println("Contains Rahul : " + set.contains("Rahul"));

        // ---------------- isEmpty() ----------------
        System.out.println("Is Empty : " + set.isEmpty());

        // ---------------- remove() ----------------
        set.remove("Karan");
        System.out.println("After remove(Karan) : " + set);

        // ---------------- Iterator ----------------
        System.out.println("\nIterator");

        Iterator<String> itr = set.iterator();

        while (itr.hasNext()) {
            System.out.println(itr.next());
        }

        // ---------------- enhanced for loop ----------------
        System.out.println("\nFor Each Loop");

        for (String s : set) {
            System.out.println(s);
        }

        // ---------------- clone() ----------------
        HashSet<String> clone = (HashSet<String>) set.clone();
        System.out.println("\nCloned Set : " + clone);

        // ---------------- equals() ----------------
        System.out.println("Set equals Clone : " + set.equals(clone));

        // ---------------- hashCode() ----------------
        System.out.println("HashCode : " + set.hashCode());

        // ---------------- addAll() ----------------
        HashSet<String> set2 = new HashSet<>();

        set2.add("Virat");
        set2.add("Rohit");
        set2.add("Amit");

        set.addAll(set2);

        System.out.println("\nAfter addAll() : " + set);

        // ---------------- containsAll() ----------------
        System.out.println("Contains All : " + set.containsAll(set2));

        // ---------------- removeAll() ----------------
        set.removeAll(set2);
        System.out.println("After removeAll() : " + set);

        // ---------------- retainAll() ----------------
        HashSet<String> set3 = new HashSet<>();

        set3.add("Aniket");
        set3.add("Pooja");

        set.retainAll(set3);

        System.out.println("After retainAll() : " + set);

        // ---------------- toArray() ----------------
        Object[] arr = set.toArray();

        System.out.print("\nArray : ");

        for (Object obj : arr) {
            System.out.print(obj + " ");
        }

        System.out.println();

        // ---------------- clear() ----------------
        HashSet<String> temp = (HashSet<String>) set.clone();
        temp.clear();

        System.out.println("\nAfter clear() : " + temp);

        // ---------------- isEmpty() ----------------
        System.out.println("Temp is Empty : " + temp.isEmpty());

        // ---------------- toString() ----------------
        System.out.println("toString() : " + set.toString());
		
		
		
		
	}
	

}
