package Validator;

/**
 *This class is responisble for Validating the Customer data
 *@author jatin kumar soni
 

 */
public class CustomerValidator {
	
	/**
	 * This method is responsible for checking prodcutId is valid or not
	 * valid rule as follows :
	 * 1. CustomerId should start with CUST-000
	 * 2. CustomerId length is min 8 and max 15
	 * 3. CustomerId should not be empty
	 * @author Jatin Kumar Soni
	 * @param customerId
	 * @return
	 */
	private ProductValidator productValidator;
	public CustomerValidator()
	{
		this.productValidator=new ProductValidator();
	}
	public static boolean validCustomerId(String customerId)
	{
		if(customerId.length()<8 || customerId.length()>15)
		{
			return false;
		}
		else if(customerId.isEmpty())
		{
			return false;
		}
		for(int i=0;i<customerId.length();i++)
		{
			char c = customerId.charAt(i);
			if(!Character.isLetterOrDigit(c) && c != '-')
			{
				return false;
			}
		}
		return true;
	}
	/**
	 * validName() method is checking name should be:
	 * min len 3 and max 30
	 * only letter
	 * name should not be empty
	 * @return
	 * @author Jatin Kumar Soni
	 */
	public  boolean validCustomerName(String name)
	{
		try {
			for(int i=0;i<name.length();i++)
			{
				char c=name.charAt(i);
				if(name.length() >  3 && name.length() <=30)
				{
					continue;
				}
				else if(Character.isLetter(c))
				{
					continue;
				}
				else {
					return false;
				}
			}
			
		} catch (Exception e) {
			
			e.printStackTrace();
		}
		return true;
	}
	/**
	 * This method will validate email
	 * email should be abc@gmail.com
	 * email should not be empty
	 * @author jatin
	 * @param email
	 * @return
	 */
	public  boolean validCustomerEmail(String email)
	{
		
		if(email.isEmpty())
		{
			return false;
		}
		for(int i=0;i<email.length();i++)
		{
			char c= email.charAt(i);
			if(!email.contains("@"))
			{
				return false;
			}
			if(!email.contains("."))
			{
				return false;
			}
			if( Character.isLetterOrDigit(c))
			{
				continue;
			}
			else if(c=='@')
			{
				continue;
			}
			else if(c == '.') {
				continue;
			}
			
			else {
				return false;
			}
		}
		
		return true;
	}

	
	/**
	 * This method should validate customer mobile number
	 * 1. should be 10 digit
	 * 2. should not be empty
	 * 3. all digit should be number no letter or anything
	 * @author jatin
	 * @param mobile
	 * @return
	 */
	
	public boolean validCustomerMobileNumber(String mobile)
	{
		if(mobile.isEmpty() && mobile.length()>10 && mobile.length()<10)
		{
			return false;
		}
		for(int i=0;i<mobile.length();i++)
		{
			char c=mobile.charAt(i);
			if(Character.isDigit(c)) {
				continue;
			}
			else {
				return false;
			}
		}
		return true;
	}
	/**
	 * This Method is responsible for validating the address
	 * 1.  should not be empty
	 * 2.  should not exceed 50
	 * 
	 * @author Jatin Kumar Soni
	 * @param address
	 * @return
	 */
	public boolean validCustomerAddress(String address)
	{
		return !address.isEmpty() && address.length() <=50  && address.length() >=0;
		
	}
	/**
	 * Password should must follow this rule:
	 * 1.password length must be greater than 3 and less than 30
	 * 2. password should have letter
	 * 3. password should have special character
	 * 4. password should have digits(0-9)
	 * @author jatin
	 * @param pass
	 * @return
	 */
	public boolean validPassword(String pass)
	{
		 if (pass == null || pass.length() < 3 || pass.length() > 30)
		    {
		        return false;
		    }

		    for (int i = 0; i < pass.length(); i++)
		    {
		        char c = pass.charAt(i);

		        if (Character.isLetterOrDigit(c))
		        {
		            continue;
		        }
		        else if (c == '@' || c == '#' || c == '!'
		                || c == '$' || c == '%' || c == '^'
		                || c == '&' || c == '*' || c == ' '
		                || c == '.')
		        {
		            continue;
		        }
		        else
		        {
		            return false;
		        }
		    }

		    return true;
		
	}

}
