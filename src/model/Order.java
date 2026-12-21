package model;

import java.util.List;

public class Order {
	private String orderId;
	private String  customerId ;
	private List<ShoppingCart>cart;
	private double totalPrice;
	private String orderStatus;
	private String orderDate;
	public Order(String orderId, String customerId, List<ShoppingCart> cart, double totalPrice, String orderStatus,
			String orderDate) {
		super();
		this.orderId = orderId;
		this.customerId = customerId;
		this.cart = cart;
		this.totalPrice = totalPrice;
		this.orderStatus = orderStatus;
		this.orderDate = orderDate;
	}
	public String getOrderId() {
		return orderId;
	}
	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}
	public String getCustomerId() {
		return customerId;
	}
	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}
	public List<ShoppingCart> getCart() {
		return cart;
	}
	public void setCart(List<ShoppingCart> cart) {
		this.cart = cart;
	}
	public double getTotalPrice() {
		return totalPrice;
	}
	public void setTotalPrice(double totalPrice) {
		this.totalPrice = totalPrice;
	}
	public String getOrderStatus() {
		return orderStatus;
	}
	public void setOrderStatus(String orderStatus) {
		this.orderStatus = orderStatus;
	}
	public String getOrderDate() {
		return orderDate;
	}
	public void setOrderDate(String orderDate) {
		this.orderDate = orderDate;
	}
	
}
