package repository;

import java.util.ArrayList;
import java.util.List;

import database.CartDB;
import model.Customer;
import model.Product;
import model.ShoppingCart;

public class CartRepository {
	
	/**
	 * 	private String prodId;
	private String prodName;
	private String quantity;
	private double totalPrice;
	 * @param p
	 */
	public void addToCartDB(Customer c , Product p)
	{
		 String prodId=p.getProdId();
		 String prodName=p.getProdName();
		 int quantity=p.getQuantity();
		 double totalPrice=p.getPrice();
		 ShoppingCart sp = new ShoppingCart(prodId, prodName, quantity, totalPrice);
		 List<ShoppingCart>shopCart=new ArrayList<>();
		 shopCart.add(sp);
		 CartDB.cartDB.put(c.getCustomerId(), shopCart);
	}
	public void viewCartItems(Customer c)
	{
		int totalPrice=0;
		for(String cust :CartDB.cartDB.keySet() )
		{
			if(cust.equalsIgnoreCase(c.getCustomerId()))
			{
				 for(int i=0;i<CartDB.cartDB.get(c.getCustomerId()).size();i++)
				 {
					 System.out.println(CartDB.cartDB.get(c.getCustomerId()).get(i));
					 totalPrice+=CartDB.cartDB.get(c.getCustomerId()).get(i).getTotalPrice();
				 }
			}
			
		}
		System.out.println("-------**------------\nTotal Price: "+totalPrice);
	}
	public void removeFromCart(Customer c) {
		
		
	}


}
