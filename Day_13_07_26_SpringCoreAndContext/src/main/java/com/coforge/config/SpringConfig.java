package com.coforge.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import com.coforge.beans.Laptop;
import com.coforge.beans.Manufacture;

@Configuration
@ComponentScan("com.coforge")


public class SpringConfig {

//	@Bean("lap")
//	public Laptop getLaptop() {
//		return new Laptop("Dell", 312313, "1Tb", "2Tb", "512Gb", "black", getManufactureInfo());
//		
//	}
//	
//	@Bean("man")
//	public Manufacture getManufactureInfo() {
//		return new Manufacture(111, "india", "bharat");
//	}
	
	
	
}
