package repository;

import java.util.ArrayList;

import java.util.List;

import database.CustomerDB;
import database.ProductDB;
import exception.CustomerNotFoundException;

import exception.ProductNotFoundException;
import model.*;


public class CustomerReposiotry {
	
	public void viewAllCustomers() throws CustomerNotFoundException
	{
		for(Customer c : CustomerDB.customerDB.values())
		{
			if(c==null)
			{
				throw new CustomerNotFoundException("Customer data is not available , please try after some time");
		
			}
			
			disp(c);
			
		}
	}
	private void disp(Customer c)
	{
		System.out.println("------------**------------");
		System.out.println("Customer ID: "+c.getCustomerId());
		System.out.println("Customer Name: "+c.getCustomerName());
		System.out.println("Customer Email: "+c.getEmail());
		System.out.println("Custmer Mobile: "+c.getMobile());
		System.out.println("Customer Address: "+c.getAddress());
	}
	public void registerCustomerInCustomerDB(Customer c) {
		CustomerDB.customerDB.put(c.getCustomerId(), c);
		
	}

	public  Customer loginCustomer(String loginId, String password) {
		
		for(String c : CustomerDB.customerDB.keySet())
		{
				Customer cust=CustomerDB.customerDB.get(c);
				if(c.equals(loginId) && password.equals(cust.getPassword()))
				{
					return cust;
				}
				
		}
		return null;
	}

	public List<Product> fetchAllProductsFromDB(String name) {
		List<Product>result=new ArrayList<>();
		for(Product p : ProductDB.productDB)
		{
			if(p.getProdName().toLowerCase().trim().contains(name.toLowerCase().trim()))
			{
				result.add(p);
			}
			if(p.getBrand().toLowerCase().trim().contains(name.toLowerCase().trim()))
			{
				result.add(p);
			}
			if(p.getCategory().toLowerCase().trim().contains(name.toLowerCase().trim()))
			{
				result.add(p);
			}
			
			
		}
		
		return result.size()>0 ? result : null;
	}
	public void searchCustomer(String custId)throws ProductNotFoundException
	{
		for(String id : CustomerDB.customerDB.keySet())
		{
			if(CustomerDB.customerDB.containsKey(custId))
			{
				Customer c = CustomerDB.customerDB.get(id);
				throw new ProductNotFoundException(c.getCustomerId()+"is already exisit");
			}
		}
	}
	public boolean forgetPassword(String custId,String pass) 
	{
		for(String id : CustomerDB.customerDB.keySet())
		{
			if(CustomerDB.customerDB.containsKey(custId))
			{
				Customer c = CustomerDB.customerDB.get(id);
				c.setPassword(pass);
				return true;
			}
		}
		return false;
	}

}
