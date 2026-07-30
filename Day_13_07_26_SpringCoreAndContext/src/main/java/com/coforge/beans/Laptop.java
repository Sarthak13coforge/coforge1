package com.coforge.beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@ToString

@Component("lap")

@Scope("prototype")
@PropertySource(value ="classpath:info.properties")

public class Laptop {
	
	
//	 	@Value("Dell")
//	    private String brand;
//
//	    @Value("312313")
//	    private double price;
//
//	    @Value("16 GB")
//	    private String ramCapacity;
//
//	    @Value("1 TB")
//	    private String hardDiskCapacity;
//
//	    @Value("512 GB")
//	    private String ssdCapacity;
//
//	    @Value("Black")
//	    private String colour;
	
	// dynamic data
	
	@Value("${Laptop.brand}")
	private String brand;

	@Value("${Laptop.price}")
	private double price;

	@Value("${Laptop.ramCapacity}")
	private String ramCapacity;

	@Value("${Laptop.hardDiskCapacity}")
	private String hardDiskCapacity;

	@Value("${Laptop.ssdCapacity}")
	private String ssdCapacity;

	@Value("${Laptop.colour}")
	private String colour;
	
	@Autowired
	private Manufacture manufacture;
	
}
