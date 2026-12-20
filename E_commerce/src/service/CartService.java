package service;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import exception.InsufficientStockException;
import exception.ProductFoundException;
import model.Customer;
import model.Product;
import model.ShoppingCart;
import repository.*;

public class CartService {
	CustomerService customerService;
	CartRepository cartRepository;
	ProductService productService;

	public CartService() {
		super();
		this.customerService = new CustomerService();
		this.cartRepository = new CartRepository();
		this.productService = new ProductService();
	}
	
	/**
	 * This method will add product to cart of particular customer
	 * @param productName
	 * @param scanner
	 * @author jatin
	 */
	public void addToCart(String prod, Scanner sc,Customer c) throws InsufficientStockException,ProductFoundException
	{
		List<Product> shopCart = customerService.searchProductByName(prod);

		  if (shopCart == null || shopCart.isEmpty())
		    {
		        
		        throw new ProductFoundException("Product not found");
		    }
		int i = 1;
		boolean permission = true;
		while (permission) {
			System.out.print("Enter Prod name you want to add to cart: ");
			String addProd = sc.nextLine().trim();
			for (Product p : shopCart) {
				if (p.getProdName().equals(addProd)) 
				{
					if(p.getQuantity() > 0)
					{
						cartRepository.addToCartDB(c,p);
						p.setQuantity(p.getQuantity()-1);
						System.out.println(i + ". Item is added");
						i++;
						break;
					}
					else {
						throw new InsufficientStockException("Product is out of stock");
					}
					
				}
			}

			System.out.print("Do you want add more product?(Yes/No): ");
			String perm = sc.nextLine();
			if (perm.toLowerCase().equals("yes")) 
			{
				shopCart = customerService.searchProductByName(prod);
//				customerService.searchProductByName(prod);
		
			} else if (perm.toLowerCase().equals("no")) {
				permission = false;
			}
		}

	}
	public void viewCart(Customer c)
	{
		cartRepository.viewCartItems(c);
	}
	public void removeCart(Customer c)
	{
		cartRepository.removeFromCart(c);
	}

}
