package model;

public class Product {
	
	private String productName;
	private String prodId;
	private String category;
	private double price;
	private int quantity;
	private String brand;
	public Product(String prodName, String prodId, String category, double price, int quantity, String brand) {
		super();
		this.productName = prodName;
		this.prodId = prodId;
		this.category = category;
		this.price = price;
		this.quantity = quantity;
		this.brand = brand;
	}
	public String getProdName() {
		
		return productName;
	}
	public void setProdName(String prodName) {
		this.productName = prodName;
	}
	public String getProdId() {
		return this.prodId;
	}
	public void setProdId(String prodId) {
		this.prodId = prodId;
	}
	public String getCategory() {
		return this.category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public double getPrice() {
		return this.price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public int getQuantity() {
		return this.quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public String getBrand() {
		return this.brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	@Override 
	public String toString()
	{
		return "Product Id: "+this.getProdId()+"\n"
				+"Product name: "+this.getProdName()+"\n"
				+"Product Brand: "+this.getBrand()+"\n"
				+"Product Price: "+this.getPrice()+"\n"
				+"Product Quantity: "+this.getQuantity()+"\n"
				+"Product Category: "+this.getCategory()+"\n";
	}
	
	
	

}
