package repository;

import java.util.List;

import database.CartDB;
import database.CustomerDB;
import database.OrderDB;
import exception.CustomerNotFoundException;
import exception.OrderNotFoundException;
import model.Customer;
import model.Order;
import model.ShoppingCart;

public class OrderReposiotry {
	CartRepository cartRepository;
	
	
	
	public OrderReposiotry() {
		super();
		this.cartRepository = cartRepository;
	}

	/**
	 * This Method is responsible for displaying all orders from OrderDB
	 * @author jatin
	 * @throws OrderNotFoundException
	 */
	public void viewAllOrders() throws OrderNotFoundException
	{
		for(Order o : OrderDB.orderDB)
		{
			if(o==null)
			{
				throw new OrderNotFoundException("Order  is not available , please try after some time");
		
			}
			System.out.println("Order id: "+o.getOrderId());
			System.out.println("Customer id: "+o.getCustomerId());
			System.out.println("Total Item in shopping cart: "+o.getCart().size());
			System.out.println("Order Status: "+o.getOrderStatus());
			System.out.println("Date of Order: "+o.getOrderDate());
			System.out.println("Total Price : "+o.getTotalPrice());
			
			
		}
		
//		public void placeOrder()
//		{
//			for(List<ShoppingCart> shopCart: CartDB.cartDB.values() )
//			{
//				if(shopCart.size() > 0)
//				{
//					
//				}
//			}
//		}
	}

}
