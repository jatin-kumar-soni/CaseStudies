package Validator;

import model.Product;

/**
 * This class is responsible for validating product data
 * @author Jatin Kumar Soni
 */

public class ProductValidator {
	
	/**
	 * validName() method is checking name should be:
	 * min len 3 and max 30
	 * only letter
	 * name should not be empty
	 * @return
	 * @author Jatin Kumar Soni
	 */
	public  boolean validName(String name)
	{
		
		if(name.length()<3 || name.length()>30)
		{
			return false;
		}
		else if(name==null || name.isEmpty())
		{
			return false;
		}
		for(int i=0;i<name.length();i++)
		{
			char c = name.charAt(i);
			if(!Character.isLetterOrDigit(c) && c!=' ')
			{
				return false;
			}
		}
		return true;
	}
	/**
	 * This method is responsible for checking prodcutId is valid or not
	 * valid rule as follows :
	 * 1. productId should start with PROD-000
	 * 2. productId length is min 8 and max 15
	 * 3. productId should not be empty
	 * @author Jatin Kumar Soni
	 * @param prodId
	 * @return
	 */
	public  boolean validProdId(String prodId)
	{
		if(prodId.length()<8 || prodId.length()>15)
		{
			return false;
		}
		else if(prodId.isEmpty())
		{
			return false;
		}
		for(int i=0;i<prodId.length();i++)
		{
			char c = prodId.charAt(i);
			if(!Character.isLetterOrDigit(c) && c != '-')
			{
				return false;
			}
		}
		return true;
	}
	/**
	 * This method is responsible for check category is valid or not. which follow rules :-
	 * 1. not empty
	 * 2. only letters
	 * @author Jatin Kumar Soni
	 * @param category
	 * @return
	 */
	public  boolean validProdCategory(String category)
	{
		
		 if(category.isEmpty())
		{
			return false;
		}
		for(int i=0;i<category.length();i++)
		{
			char c = category.charAt(i);
			if(!Character.isLetter(c) )
			{
				return false;
			}
		}
		return true;
		
	}
	/**
	 * This method is responible for validating the amount
	 * 1. should not be negative
	 * 2. should not be greater than limit(12digit)
	 * @author Jatin Kumar soni
	 * @param price
	 * @return
	 */
	public boolean validPrice(double price)
	{
		return price>=0.0 && price<=Double.MAX_VALUE; 
	}
	/**
	 * This method is responsible for validating the quantity
	 * 1. min quantity should be 0
	 * 2. quantity should be negative
	 * 
	 * @param quantity
	 * @return
	 */
	public boolean validQuantity(int quantity)
	{
		return quantity>=0 && quantity<=Integer.MAX_VALUE; 
	}
	/**
	 * This method is validate brand is valid String or not
	 * 1. brand name should not be empty
	 * 2. brand name should not have special character
	 * 
	 * @author Jatin Kumar Soni
	 * @param brand
	 * @return
	 */
	public boolean validBrand(String brand)
	{
		if(brand.isEmpty())
		{
			return false;
		}
		for(int i=0;i<brand.length();i++)
		{
			char c=brand.charAt(i);
			if(Character.isLetterOrDigit(c) ||  Character.isWhitespace(c))
			{
				continue;
			}
			else {
				return false;
			}
		}
		return true;
	}
}
