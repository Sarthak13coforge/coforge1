package com.coforge.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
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

@Component("man")
@PropertySource(value ="classpath:info.properties")
public class Manufacture {
//		@Value("111")
//	    private int mid;
//
//	    @Value("India")
//	    private String company;
//
//	    @Value("Bharat")
//	    private String address;
	
	// dynamic data
	
	@Value("${Manufacture.mid}")
	private int mid;

	@Value("${Manufacture.company}")
	private String company;

	@Value("${Manufacture.address}")
	private String address;
	
}
