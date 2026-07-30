package com.coforge.Day_06_07_26_CollectionsPrj;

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
public class Product implements Comparable<Product> {
	private int prodId;
	private String prodName;
	private double prodCost;
	private int nou;
	@Override
	public int compareTo(Product o) {
		// TODO Auto-generated method stub
		return this.getProdName().compareTo(o.getProdName());
	}
	
	
}
