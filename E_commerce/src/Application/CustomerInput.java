package Application;

import java.util.InputMismatchException;
import java.util.Scanner;

import model.Customer;
import model.Product;

public class CustomerInput {
	
	public static Customer inputData(Scanner sc)
	{
		try {
			sc.nextLine();
			System.out.print("Enter CustomerId: ");
			String custId=sc.nextLine();
			System.out.print("Enter Password: ");
			String pass=sc.nextLine();
			System.out.print("Enter Customer Name: ");
			String custName=sc.nextLine();
			System.out.print("Enter Email id: ");
			String email=sc.nextLine();
			System.out.print("Enter Mobile Number: ");
			String mobile=sc.nextLine();
			
			System.out.print("Enter Address: ");
			String address=sc.nextLine();
			
			Customer customer= new Customer(pass, custId, custId, email, mobile, address);
			return customer;
			}
			catch(InputMismatchException e)
			{
				System.out.println("Enter correct input of current field");
			}
			return null;
	}

}
