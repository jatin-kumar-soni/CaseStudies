package service;
import java.util.Scanner;

import Validator.ProductValidator;
import exception.CustomerNotFoundException;
import exception.OrderNotFoundException;
import exception.ProductNotFoundException;
import model.*;
import repository.CustomerReposiotry;
import repository.OrderReposiotry;
import repository.ProductReposiotry;
/**
 * This class is responsible for Business rule for Product
 */
public class ProductService {
	private ProductValidator productValidator;
    private ProductReposiotry productReposiotry;
    private CustomerReposiotry customerReposiotry;
    private OrderReposiotry orderReposiotry;

    public ProductService() {
        this.productValidator = new ProductValidator();
        this.productReposiotry = new ProductReposiotry();
        this.customerReposiotry = new CustomerReposiotry();
        this.orderReposiotry = new OrderReposiotry();
    }
	
	
	public void addProduct(Product p)
	{
		// validate prodName
		if(!productValidator.validName(p.getProdName()))
		{
			System.out.println (productValidator.validName(p.getProdName()));
			System.err.println("\nName should be valid, please enter correct name\n");
			return;
		}
		// validate prodId
		if(!productValidator.validProdId(p.getProdId()))
		{
			System.err.println("\nId should be valid, please enter correct Id\n");
			return;
		}
		// validate category
		if(!productValidator.validProdCategory(p.getCategory()))
		{
			System.err.println("\nCategory should be valid, please enter correct Category\n");
			return;
		}
		// validate price
		if(!productValidator.validPrice(p.getPrice()))
		{
			System.err.println("\nPrice should be valid, please enter correct Price\n");
			return;
		}
		// validate quantity
		if(!productValidator.validQuantity(p.getQuantity()))
		{
			System.err.println("\nQuantity should be valid, please enter correct Quantity\n ");
			return;
		}
		// validate brand
		if(!productValidator.validBrand(p.getBrand()))
		{
			System.err.println("\nBrand should be valid, please enter correct Brand\n ");
			return;
		}
	
		productReposiotry.addProductToDB(p);
		System.out.println("Product is added successfully");
		
	}
	
	public void viewProducts()
	{
		try {
			productReposiotry.viewAllProducts();
		}
		catch(ProductNotFoundException e)
		{
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
		
	}
	public Product searchProducts(String prodId)
	{
		if(!productValidator.validProdId(prodId))
		{
			System.err.println("invalid product id , please correct the product id !!");
			return null;
		}
		try {
			return productReposiotry.searchProductFromProductDB(prodId);
		}
		catch(ProductNotFoundException e)
		{
			System.out.println(e.getMessage());
		}
		return null;
		
	}
	public Product updateProduct(String prodId,Scanner sc)
	{
		try {
			return productReposiotry.updateProductInProdcutDB(prodId,sc);
		} catch (ProductNotFoundException e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
		return null;
	}
	public boolean deleteProduct(String prodId)
	{
		boolean deleted=false;
		if(!productValidator.validProdId(prodId))
		{
			System.out.println("Enter valid product Id");
			return deleted;
		}
		try {
			 deleted= productReposiotry.deleteProdctFromProductDB(prodId);
		} catch (ProductNotFoundException e) {
	
			e.printStackTrace();
		}
		return deleted;
	}
	public void viewCustomers()
	{
		try {
			customerReposiotry.viewAllCustomers();
		} catch (CustomerNotFoundException e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
	}
	public void viewOrders()
	{
		try {
			orderReposiotry.viewAllOrders();
		} catch (OrderNotFoundException e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
	}
	

}
