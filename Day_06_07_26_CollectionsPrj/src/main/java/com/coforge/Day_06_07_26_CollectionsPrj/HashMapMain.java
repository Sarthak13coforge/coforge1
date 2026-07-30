package com.coforge.Day_06_07_26_CollectionsPrj;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class HashMapMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 HashMap<Integer, String> map = new HashMap<>();

	        // ---------------- put() ----------------
	        map.put(101, "Aniket");
	        map.put(102, "Pooja");
	        map.put(103, "Rahul");
	        map.put(104, "Karan");
	        map.put(105, "Amit");

	        // Duplicate Key (Value gets updated)
	        map.put(101, "Aniket Dogra");

	        // null key and null value
	        map.put(null, "Null Key");
	        map.put(106, null);

	        System.out.println("HashMap : " + map);

	        // ---------------- size() ----------------
	        System.out.println("Size : " + map.size());

	        // ---------------- get() ----------------
	        System.out.println("Value at key 102 : " + map.get(102));

	        // ---------------- containsKey() ----------------
	        System.out.println("Contains Key 103 : " + map.containsKey(103));

	        // ---------------- containsValue() ----------------
	        System.out.println("Contains Value Rahul : " + map.containsValue("Rahul"));

	        // ---------------- isEmpty() ----------------
	        System.out.println("Is Empty : " + map.isEmpty());

	        // ---------------- keySet() ----------------
	        System.out.println("\nKeys");
	        Set<Integer> keys = map.keySet();

	        for (Integer key : keys) {
	            System.out.println(key);
	        }

	        // ---------------- values() ----------------
	        System.out.println("\nValues");
	        Collection<String> values = map.values();

	        for (String value : values) {
	            System.out.println(value);
	        }

	        // ---------------- entrySet() ----------------
	        System.out.println("\nKey - Value Pair");

	        for (Map.Entry<Integer, String> entry : map.entrySet()) {
	            System.out.println(entry.getKey() + " -> " + entry.getValue());
	        }

	        // ---------------- replace() ----------------
	        map.replace(103, "Rohit");
	        System.out.println("\nAfter replace() : " + map);

	        // ---------------- putIfAbsent() ----------------
	        map.putIfAbsent(107, "Virat");
	        map.putIfAbsent(102, "Sachin");

	        System.out.println("After putIfAbsent() : " + map);

	        // ---------------- remove(key) ----------------
	        map.remove(104);
	        System.out.println("After remove(key) : " + map);

	        // ---------------- remove(key,value) ----------------
	        map.remove(105, "Amit");
	        System.out.println("After remove(key,value) : " + map);

	        // ---------------- getOrDefault() ----------------
	        System.out.println("Key 500 : " + map.getOrDefault(500, "Not Found"));

	        // ---------------- clone() ----------------
	        HashMap<Integer, String> clone =
	                (HashMap<Integer, String>) map.clone();

	        System.out.println("Cloned Map : " + clone);

	        // ---------------- equals() ----------------
	        System.out.println("Map equals Clone : " + map.equals(clone));

	        // ---------------- hashCode() ----------------
	        System.out.println("HashCode : " + map.hashCode());

	        // ---------------- putAll() ----------------
	        HashMap<Integer, String> map2 = new HashMap<>();

	        map2.put(201, "Java");
	        map2.put(202, "Python");

	        map.putAll(map2);

	        System.out.println("After putAll() : " + map);

	        // ---------------- clear() ----------------
	        HashMap<Integer, String> temp =
	                (HashMap<Integer, String>) map.clone();

	        temp.clear();

	        System.out.println("After clear() : " + temp);

	        // ---------------- isEmpty() ----------------
	        System.out.println("Temp is Empty : " + temp.isEmpty());

	        // ---------------- toString() ----------------
	        System.out.println("toString() : " + map.toString());

	}

}
