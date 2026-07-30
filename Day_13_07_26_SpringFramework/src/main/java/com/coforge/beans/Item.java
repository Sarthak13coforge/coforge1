package com.coforge.beans;

public class Item {
	private int id;
	private String itemName;
	private double itemCost;
	public Item() {
		super();
	}
	public Item(int id, String itemName, double itemCost) {
		super();
		this.id = id;
		this.itemName = itemName;
		this.itemCost = itemCost;
	}
	
	
	// setteres
	
	
	


//	public void setId(int id) {
//		this.id = id;
//	}
//
//
//	public void setItemName(String itemName) {
//		this.itemName = itemName;
//	}
//
//
//	public void setItemCost(double itemCost) {
//		this.itemCost = itemCost;
//	}
	@Override
	public String toString() {
		return "Item [id=" + id + ", itemName=" + itemName + ", itemCost=" + itemCost + "]";
	}
	
	

}
