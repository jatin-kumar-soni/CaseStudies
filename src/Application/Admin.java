package Application;

import java.util.InputMismatchException;
import java.util.Scanner;

import model.Product;

public class Admin {
	
	public static Product inputProduct(Scanner sc)
	{
		try {
		sc.nextLine();
		System.out.print("Enter Product ProductId: ");
		String prodId=sc.nextLine();
		System.out.print("Enter Product Name: ");
		String prodName=sc.nextLine();
		System.out.print("Enter Prodcut Category: ");
		String prodCategory=sc.nextLine();
		System.out.print("Enter Product Price");
		double price=sc.nextDouble();
		sc.nextLine();
		System.out.print("Enter Product quantity: ");
		int quantity=sc.nextInt();
		sc.nextLine();
		System.out.print("Enter Product brand: ");
		String brand=sc.nextLine();
		Product p= new Product(prodName, prodId, prodCategory, price, quantity, brand);
		return p;
		}
		catch(InputMismatchException e)
		{
			System.out.println("Enter correct input of current field");
		}
		return null;
		
	}

}
