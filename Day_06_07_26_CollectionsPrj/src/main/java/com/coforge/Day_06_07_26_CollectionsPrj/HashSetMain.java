package com.coforge.Day_06_07_26_CollectionsPrj;

import java.util.HashSet;
import java.util.Iterator;

public class HashSetMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashSet<Integer> hs = new HashSet<>();

        // 1. add()
        hs.add(10);
        hs.add(20);
        hs.add(30);
        hs.add(20);   // duplicate ignored

        System.out.println("HashSet : " + hs);

        // 2. addAll()
        HashSet<Integer> hs2 = new HashSet<>();
        hs2.add(40);
        hs2.add(50);

        hs.addAll(hs2);
        System.out.println("After addAll : " + hs);

        // 3. contains()
        System.out.println(hs.contains(20));

        // 4. remove()
        hs.remove(30);
        System.out.println(hs);

        // 5. size()
        System.out.println(hs.size());

        // 6. isEmpty()
        System.out.println(hs.isEmpty());

        // 7. iterator()
        Iterator<Integer> itr = hs.iterator();

        while(itr.hasNext()) {
            System.out.println(itr.next());
        }

        // 8. for-each loop
        for(Integer x : hs) {
            System.out.println(x);
        }

        // 9. clone()
        HashSet<Integer> copy =
            (HashSet<Integer>) hs.clone();

        System.out.println(copy);

        // 10. removeAll()
        hs.removeAll(hs2);
        System.out.println(hs);

        // 11. retainAll()
        hs.add(100);
        hs.add(200);

        hs.retainAll(copy);
        System.out.println(hs);

        // 12. clear()
        hs.clear();

        // 13. isEmpty()
        System.out.println(hs.isEmpty());
	}

}
