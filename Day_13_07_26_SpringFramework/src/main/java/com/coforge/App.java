package com.coforge;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.coforge.beans.Hello;
import com.coforge.beans.Item;
import com.coforge.beans.Order;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
    	
//    	ApplicationContext context = new ClassPathXmlApplicationContext("hello-bean.xml");
//     Hello h= (Hello) context.getBean("hello"); //crate a hello bean i.e simple class
//    	h.sayHello();
//    
//    	ApplicationContext context = new ClassPathXmlApplicationContext("item-bean.xml");
//        Item i1= (Item) context.getBean("item"); //crate a hello bean i.e simple class
//       	System.out.println(i1);
       	
       //	ApplicationContext context = new ClassPathXmlApplicationContext("item-bean.xml");
//        Item i2= (Item) context.getBean("item2"); //crate a hello bean i.e simple class
//       	System.out.println(i2);
    	

    	ApplicationContext context = new ClassPathXmlApplicationContext("order-item-bean.xml");
        Order i1= (Order) context.getBean("ord"); //crate a hello bean i.e simple class
       	System.out.println(i1);
       	
       }
    	
    
}
