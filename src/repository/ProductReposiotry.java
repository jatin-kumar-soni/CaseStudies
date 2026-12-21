package repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import Validator.ProductValidator;
import database.ProductDB;
import exception.ProductNotFoundException;
import model.Product;

public class ProductReposiotry 
{
	ProductValidator productValidator;
	Product p;
	public ProductReposiotry()
	{
		this.productValidator=new ProductValidator();
		
	}
	public void addProductToDB(Product p)
	{
		ProductDB.productDB.add(p);
	}
	
	public void viewAllProducts() throws ProductNotFoundException
	{
		int size=ProductDB.productDB.size();
		if(size <= 0)
		{
			throw new ProductNotFoundException("No Product is present right now,Sorry for inconveince");
		}
		for( Product p :ProductDB.productDB )
		{
			System.out.println("-------**----------");
			System.out.println("Product Id: "+p.getProdId());
			System.out.println("Product Name: "+p.getProdName());
			System.out.println("Product Category: "+p.getCategory());
			System.out.println("Product Price: "+p.getPrice());
			System.out.println("Product Quantity: "+p.getQuantity());
			System.out.println("Product Brand: "+p.getBrand());
		}
	}
	public Product searchProductFromProductDB(String prod) throws ProductNotFoundException
	{
		for(Product p :ProductDB.productDB )
		{
			if(p.getProdId().toLowerCase().equals(prod.toLowerCase()))
			{
				return p;
			}
			
			
			else if(p.getProdName().toLowerCase().contains(prod.toLowerCase()))
			{
				return p;
			}
			else if(p.getCategory().toLowerCase().contains(prod.toLowerCase()))
			{
				return p;
			}
			else if(p.getBrand().toLowerCase().contains(prod.toLowerCase())) {
				return p;
			}
		}
		throw new ProductNotFoundException("Product is not available, try with different product id");
		
	}
	
	public List<Product> searchAllProductFromProductDB(String prod) throws ProductNotFoundException
	{
		List<Product>list=new ArrayList<>();
		for(Product p :ProductDB.productDB )
		{
			if(p.getProdId().toLowerCase().equals(prod.toLowerCase()))
			{
				list.add(p);
			}
			else if(p.getProdName().toLowerCase().contains(prod.toLowerCase()))
			{
				list.add(p);
			}
			else if(p.getCategory().toLowerCase().contains(prod.toLowerCase()))
			{
				list.add(p);
			}
			else if(p.getBrand().toLowerCase().contains(prod.toLowerCase())) {
				list.add(p);
			}
		}
		if( list.size()<=0)
		{
			throw new ProductNotFoundException("Product is not available, try with different product id");
		
		}
		
		return list ;
		
		
	}
	private Product searchProductFromNameProductDB(String prodName) throws ProductNotFoundException
	{
		if(prodName.isEmpty())
		{
			System.err.println("do not enter empty name");
			return null;
		}
		for(Product p :ProductDB.productDB )
		{
			if(p.getProdName().contains(prodName))
			{
				return p;
			}
		}
		throw new ProductNotFoundException("Product is not available, try with different product Name");
		
	}
	
	public Product updateProductInProdcutDB(String prodId,Scanner sc) throws ProductNotFoundException
	{
			Product p =searchProductFromProductDB(prodId);
			System.out.println(""
					+ "1.Product Name\n"
					+ "2.Product Id\n"
					+ "3.Product Price\n"
					+ "4.Product Category\n"
					+ "5.Product Brand\n"
					+ "6.Product Quantity\n");
			
		
				System.out.print("What do you want to update?");
				int choice=sc.nextInt();
			
				switch (choice)
				{
				case 1:
					sc.nextLine();
					System.out.print("Enter Product Name: ");
					String name=sc.nextLine();
					if(!productValidator.validName(name))
					{
						System.out.println("Please Enter valid Name");
						return null;
					}
					p.setProdName(name);
					break;
				case 2:
					sc.nextLine();
					System.out.print("Enter Product Id: ");
					String id=sc.nextLine();
					if(!productValidator.validProdId(id))
					{
						System.out.println("Please Enter valid Product ");
						return null;
					}
					p.setProdId(id);
					break;
				case 3:
					sc.nextLine();
					System.out.print("Enter Product price: ");
					double price=sc.nextDouble();
					sc.nextLine();
					if(!productValidator.validPrice(price))
					{
						System.out.println("Please Enter valid Product price");
						return null;
					}
					p.setPrice(price);
					break;
				case 4:
					sc.nextLine();
					System.out.print("Enter Product Category: ");
					String category=sc.nextLine();
					if(!productValidator.validProdCategory(category))
					{
						System.out.println("Please Enter valid Product Category");
						return null;
					}
					p.setCategory(category);
					break;
				case 5:
					sc.nextLine();
					System.out.print("Enter Product brand: ");
					String brand=sc.nextLine();
					if(!productValidator.validBrand(brand))
					{
						System.out.println("Please Enter valid Product Brand");
						return null;
					}
					p.setBrand(brand);;
					break;
				case 6:
					sc.nextLine();
					System.out.print("Enter Product Quantity: ");
					int quantity=sc.nextInt();
					if(!productValidator.validQuantity(quantity))
					{
						System.out.println("Please Enter valid Product Category");
						return null;
					}
					p.setQuantity(quantity);
					break;


				default:
					break;
				}
			
				
		    
			return p;
}
		
	

	public boolean deleteProdctFromProductDB(String prodId) throws ProductNotFoundException
	{
		Product p=searchProductFromProductDB(prodId);
		if(p!=null)
		{
			return ProductDB.productDB.remove(p);
			
		}
		System.out.println("Nahi mila");
		return false;
		
	}
	
}
