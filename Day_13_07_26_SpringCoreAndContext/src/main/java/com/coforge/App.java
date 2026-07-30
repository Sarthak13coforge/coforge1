package com.coforge;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.coforge.beans.Company;
import com.coforge.beans.Laptop;
import com.coforge.beans.Programmer;
import com.coforge.config.SpringConfig;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
//       ApplicationContext context = new ClassPathXmlApplicationContext("company-bean.xml");
////       Programmer p = (Programmer) context.getBean("prj");
////       System.out.println(p);
//     
//       	Company c = (Company) context.getBean("comp");
//       	System.out.println(c);
    	
    	
    	ApplicationContext context = new AnnotationConfigApplicationContext(SpringConfig.class);
     Laptop l1= (Laptop) context.getBean("lap");
    	System.out.println(l1);
    	System.out.println(l1.hashCode());
    	
    	
    	Laptop l2 = (Laptop) context.getBean("lap");
    	System.out.println(l2);
    	System.out.println(l1.hashCode());
    	
    }
}
