 package model;

public class ShoppingCart {
	private String prodId;
	private String prodName;
	private int quantity;
	private double totalPrice;
	public ShoppingCart(String prodId, String prodName, int quantity, double totalPrice) {
		super();
		this.prodId = prodId;
		this.prodName = prodName;
		this.quantity = quantity;
		this.totalPrice = totalPrice;
	}
	public String getProdId() {
		return prodId;
	}
	public void setProdId(String prodId) {
		this.prodId = prodId;
	}
	public String getProdName() {
		return prodName;
	}
	public void setProdName(String prodName) {
		this.prodName = prodName;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public double getTotalPrice() {
		return totalPrice;
	}
	public void setTotalPrice(double totalPrice) {
		this.totalPrice = totalPrice;
	}
	@Override
	public String toString()
	{
		return "\n------------**--------\n"+
				"ProductId: "+this.getProdId() +"\n"
				+"Product name: "+this.getProdName()+"\n"
						+ "Prdouct quantity: "+this.getQuantity()+"\n";
	}
	
	

}
