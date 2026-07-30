package com.coforge.beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
//import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@ToString


public class Company {
	
	@Value("${Company.uid}")
	
	private int uid;

	@Value("${Company.cName}")
	private String cName;
	
	@Value("${Company.address}")
	private String address;
	@Autowired
	private Programmer programmer;
	
}
