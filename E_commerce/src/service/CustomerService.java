package service;

import java.util.ArrayList;

import java.util.List;
import java.util.Scanner;

import Validator.CustomerValidator;
import database.CustomerDB;
import exception.CustomerNotFoundException;
import exception.ProductNotFoundException;
import model.Customer;
import model.Product;
import repository.CustomerReposiotry;

/**
	Customer service is responsible for Business rule and reusable logic only. It do not directly interact with database
	It tells what to do, Not how to do 
 */
public class CustomerService {
	
	private CustomerReposiotry customerReposiotry;
	private CustomerValidator customerValidator;
	
	
	public CustomerService() {
		super();
		this.customerReposiotry =new CustomerReposiotry();
		this.customerValidator = new CustomerValidator();
	}

	/**
	 * registerCustomer method is responsible for registration of new customer
	 * @param customer object
	 * @return void
	 * @author jatin
	 */
	public  void registerCustomer(Customer c)
	{
		// validate Customer Name
		if(!customerValidator.validCustomerName(c.getCustomerName()))
		{
			System.err.println("Name shoud be valid ");
			return;
		}
		// validate Customer ID
		if(!customerValidator.validCustomerId(c.getCustomerId()))
		{
			System.err.println("Customer ID shoud be valid ");
			return;
		}
		// validate Email id
		if(!customerValidator.validCustomerEmail(c.getEmail()))
		{
			System.err.println("Email Id shoud be valid ");
			return;
		}
		// validate Mobile
		if(!customerValidator.validCustomerMobileNumber(c.getMobile()))
		{
			System.err.println("Mobile number shoud be valid ");
			return;
		}
		// validate Address
		if(!customerValidator.validCustomerAddress(c.getAddress()))
		{
			System.err.println("Address shoud be valid ");
			return;
		}
		try {
			customerReposiotry.searchCustomer(c.getCustomerId());
		} catch (ProductNotFoundException e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
		customerReposiotry.registerCustomerInCustomerDB(c);
		System.out.println("Regsitration Successfully Done");
	}
	/**
	 * this method will login to your account
	 * @param loginId
	 * @param password
	 * @return Customer
	 * @author jatin
	 */
	public Customer  loginCustomer(String loginId,String password)
	{
		return customerReposiotry.loginCustomer(loginId,password);
	}
	
	/**
	 * searchProductByName fetch all product with associated name
	 * @param name
	 * @return List<Product>
	 * @author jatin
	 */
	
	public List<Product> searchProductByName(String name)
	{
		try {
			
			List<Product>result= customerReposiotry.fetchAllProductsFromDB(name);
			List<Product>ans=new ArrayList<>();
			if(result!=null)
			{
				System.out.println("Products are : ");
				for(Product p :result ) {
					ans.add(p);
					System.out.println(p);
				}
				return ans;
			}
			else {
				System.err.println(name+" is not avaialble  ");
			}
		}
		catch(Exception e){
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
		return  null;
		
	}

	public List<Product> addToCart(String prod,Scanner sc)
	{
		List<Product>ans=new ArrayList<>();
		boolean  permission=true;
		while(permission)
		{
			List<Product>cartProd=customerReposiotry.fetchAllProductsFromDB(prod);
			System.out.println("Enter Product name which listed above?");
			String prodName=sc.nextLine();
			for(Product p : cartProd)
			{
				if(prodName.equals(p.getProdName()))
				{
					ans.add(p);
				}
			}
			System.out.print("Do you want to add more Product in your cart?(Yes/No): ");
			String check=sc.nextLine();
			if(check.toLowerCase().equals("yes"))
			{
				permission=true;
			}
			else if(check.toLowerCase().equals("no"))
			{
				permission=false;
			}
		}
		return ans;
		
		
	}
	
	public void viewCustomer()
	{
		try {
			customerReposiotry.viewAllCustomers();
		} catch (CustomerNotFoundException e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
	}
	
	public void forgetPassword(String cid,String pass)
	{
		if(customerReposiotry.forgetPassword(cid, pass))
		{
			System.out.println("Password changed successfully");
		}
		else {
			System.out.println("Failed to changed password");
		}
	}
	
	
	

}
