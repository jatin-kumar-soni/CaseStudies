package repository;

import java.util.ArrayList;


import java.util.List;

import database.CartDB;

import exception.ProductNotFoundException;
import model.Customer;
import model.Order;
import model.Product;
import model.ShoppingCart;

/**
 * This class is responsible for business logic and interact with Customer Database
 */

public class CartRepository {
	private Order order;
	
	/**
	this method is responsible for add item to cart
	@param Customer object
	
	 * @param product object
	 * @param Customer object
	 * -------------------------
	 */
	/**
	 * adding cart into this list , reason behind of making static it will load one time and do not create multiple time new list
	 */
	static List<ShoppingCart> shopCart = new ArrayList<>();
	
	public void addToCartDB(Customer c , Product p)
	{
		 String prodId=p.getProdId();
		 
		 String prodName=p.getProdName();
		 
		 int quantity=p.getQuantity();
		 
		 double totalPrice=p.getPrice();
		 
		 ShoppingCart sp = new ShoppingCart(prodId, prodName, quantity, totalPrice);
		 
		
		 shopCart.add(sp);
		
		 
		 CartDB.cartDB.put(c.getCustomerId(),shopCart );
	}
	/**
	 * This method is responsible for view cart item which is added by logged in customer
	 * 
	 * @param Customer object
	 */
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
	public void removeFromCart(Customer c,String prod) throws ProductNotFoundException
	{
		boolean check=false;
		for(String custId  : CartDB.cartDB.keySet())
		{
			if(custId.equals(c.getCustomerId()))
			{
				List<ShoppingCart>fetchedShopCart=CartDB.cartDB.get(custId);
				for(ShoppingCart p : fetchedShopCart)
				{
					if(p.getProdName().equals(prod))
					{
						fetchedShopCart.remove(p);
						System.out.println(p.getProdName()+ "removed successfully");
						check=true;
						break;
					}
				}
			}
			if(check == false)
			{
				throw new ProductNotFoundException("Product is not avaialble");
			}
		}
	}


}
