package com.coforge.Day_06_07_26_CollectionsPrj;

import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class ProductMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		TreeSet<Product> productTree = new TreeSet<>();
//
//        productTree.add(new Product(101,"Laptop",55000,2));
//        productTree.add(new Product(102,"Mouse",800,5));
//        productTree.add(new Product(103,"Keyboard",1500,3));
//        productTree.add(new Product(104,"Monitor",12000,1));
//        productTree.add(new Product(105,"Mobile",25000,4));
//        productTree.add(new Product(106,"Tablet",18000,2));
//        productTree.add(new Product(107,"Headphone",2500,6));
//        productTree.add(new Product(108,"Speaker",3500,2));
//        productTree.add(new Product(109,"Printer",9500,1));
//        productTree.add(new Product(110,"Camera",45000,2));
//        productTree.add(new Product(111,"PowerBank",1500,8));
//        productTree.add(new Product(112,"Pendrive",600,10));
//        productTree.add(new Product(113,"SSD",5000,3));
//        productTree.add(new Product(114,"HardDisk",7000,2));
//        productTree.add(new Product(115,"SmartWatch",6000,4));
//
//        //this will thorw an error bex trees set needs sorted elements so we use comparable based on prodname
//        for(Product p : productTree){
//            System.out.println(p);
//        }
//        
        TreeSet<Integer> tree= new TreeSet<Integer>();
        tree.add(92);
        tree.add(4);
        tree.add(82);
        tree.add(42);
        tree.add(31);
        tree.add(41);
        tree.add(2);
        tree.add(21);
        tree.add(5);
        
        
        System.out.println(tree);
        
        Set<Integer> set= tree.descendingSet();
        System.out.println(set);
        
        System.out.println("********************************");
        Iterator<Integer> itr = tree.descendingIterator();
        while(itr.hasNext()) {
        	System.out.print(" "+ itr.next());
        }
        
        System.out.println("********************************");
        
        System.out.println(tree.ceiling(28));
        System.out.println(tree.ceiling(31));
        
        System.out.println("********************************");
        
        System.out.println(tree.floor(28));
        
        System.out.println(tree.floor(1)); // nearest large or small ele of hte given element
        
        
        System.out.println("********************************");
        
        System.out.println(tree.lower(21));
        
        System.out.println("********************************");
        System.out.println(tree.higher(31));
        
        // complate other operations
        
        
        TreeSet<Integer> ts = new TreeSet<>();

        // 1. add() → insert element
        ts.add(50);
        ts.add(10);
        ts.add(30);
        ts.add(20);

        System.out.println(ts); // [10,20,30,50]

        // 2. addAll()
        TreeSet<Integer> ts2 = new TreeSet<>();
        ts2.add(70);
        ts2.add(90);

        ts.addAll(ts2);
        System.out.println(ts);

        // 3. remove()
        ts.remove(30);
        System.out.println(ts);

        // 4. contains()
        System.out.println(ts.contains(20));

        // 5. size()
        System.out.println(ts.size());

        // 6. isEmpty()
        System.out.println(ts.isEmpty());

        // 7. first()
        System.out.println(ts.first());

        // 8. last()
        System.out.println(ts.last());

        // 9. higher()
        System.out.println(ts.higher(20));

        // 10. lower()
        System.out.println(ts.lower(50));

        // 11. ceiling()
        System.out.println(ts.ceiling(25));

        // 12. floor()
        System.out.println(ts.floor(25));

        // 13. pollFirst()
        System.out.println(ts.pollFirst());

        // 14. pollLast()
        System.out.println(ts.pollLast());

        // 15. headSet()
        System.out.println(ts.headSet(70));

        // 16. tailSet()
        System.out.println(ts.tailSet(20));

        // 17. subSet()
        System.out.println(ts.subSet(20, 90));

        // 18. descendingSet()
        System.out.println(ts.descendingSet());

        // 19. clear()
        ts.clear();

        // 20. isEmpty()
        System.out.println(ts.isEmpty());
        
        
        
	}

}
