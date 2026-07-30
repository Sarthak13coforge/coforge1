package com.coforge.beans;

import java.util.List;

public class Order {
	private int orderId;
	private List<Item> itemList;
	private double orderCost;
	
	
	public Order() {
		super();
	}

	

	public Order(int orderId, List<Item> itemList, double orderCost) {
		super();
		this.orderId = orderId;
		this.itemList = itemList;
		this.orderCost = orderCost;
	}



	@Override
	public String toString() {
		return "Order [orderId=" + orderId + ", item=" + itemList + ", orderCost=" + orderCost + "]";
	}
	
	
	

}
