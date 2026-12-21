package Application;

import java.util.ArrayList;

import java.util.List;
import java.util.Scanner;

import database.ProductDB;
import exception.InsufficientStockException;
import exception.ProductNotFoundException;
import model.Customer;
import model.Product;
import service.CartService;
import service.CustomerService;
import service.ProductService;

public class Ecommerce {
	 

	public static void main(String[] args) 
	{
		Scanner sc= new Scanner(System.in);
			
		
		ProductService productService=new ProductService();;
		CustomerService customerService=new CustomerService();
		CartService cartService=new CartService();
		
		
		while(true)
		{
			
			System.out.println("1.Admin\n2.Customer\n3.Exit");
			
			
			System.out.print("Enter your choice: ");
			int choice=sc.nextInt();
	

			if(choice  == 1)
			{
				Admin admin;
				int exit=0;
				
				while(exit!=8)
				{
					System.out.println("\t\tWELCOME ADMIN\n"
							+ " 1. Add Product\n"
							+ " 2. View Products\n"
							+ " 3. Search Product\n"
							+ " 4. Update Product\n"
							+ " 5. Delete Product\n"
							+ " 6. View Customers\n"
							+ " 7. View All Orders\n"
							+ " 8. Exit\n");
					System.out.print("Enter your Choice want to do proceed with:");
					int adminChoice=sc.nextInt();
				//	sc.nextLine();
					switch (adminChoice) {
					case 1:
						System.out.println("Adding Product");
						try {
							productService.addProduct(Admin.inputProduct(sc));
							System.out.println("size: "+ProductDB.productDB.size());
							
						} catch (Exception e) {
							
							e.printStackTrace();
						}
						
						break;
					case 2:
						System.out.println("View Product");
						productService.viewProducts();
						break;
					case 3:
						System.out.println("----Search Product---");
						
						sc.nextLine();
						System.out.print("Enter Product : ");
						String prod=sc.nextLine();
						productService.searchALlProducts(prod);
//						if(searchedProd!=null)
//						{
//							System.out.println("Product is available");
//							System.out.println("Product name: "+searchedProd.getProdName());
//						}
						break;
					case 4:
						System.out.println("--------Update Product---------");
						sc.nextLine();
						//productService.searchALlProducts(prod);
						System.out.print("Enter Product  you want to update: ");
						String id=sc.nextLine();
						//productService.searchALlProducts(id);
						if(productService.updateProduct(id,sc)!=null) {
							System.out.println("product is updated");
						}
						else 
						{
							System.err.println("failed to update");
						}
						
						break;
					case 5:
						System.out.println("Delete Product");
						sc.nextLine();
						System.out.print("Enter Product Id you want to Delete:  ");
						String delId=sc.nextLine();
						if(productService.deleteProduct(delId))
						{
							System.out.println("Deleted Successfully");
						}
						else {
							System.err.println("Failed to delete");
						}
						break;
					case 6:
						System.out.println("View Customers");
						customerService.viewCustomer();
						break;
					case 7:
						System.out.println("View All Orders");
						
						break;
					case 8:
						System.out.println("Bye Bye");
						exit=8;
						break;

					default:
						break;
					}
				}
				
			}
			else if (choice == 2) 
			{
				int exit=0;
				while(exit!=4)
				{
					System.out.println(""
							+ "1. Register\n"
							+ "2. Login\n"
							+ "3. Forget Password\n"
							+ "4. Exit\n"
							
							);
					System.out.print("Enter your Choice want to do proceed with:");
					int customerChoice=sc.nextInt();
					sc.nextLine();
					switch (customerChoice) {
					case 1:
						System.out.println("Register Your details");
						customerService.registerCustomer(CustomerInput.inputData(sc));
						break;
					case 2:
						System.out.println("Login Your Account");
						System.out.print("Enter Login id(Customer id): ");
						String loginId=sc.nextLine();
				
						System.out.print("Enter Password: ");
						String pass=sc.nextLine();
						Customer c  = customerService.loginCustomer(loginId,pass);
						if(c!=null)
						{
							System.out.println("Login successfull");
							int out=0;
							while(out!=9)
							{
								List<Product>prodInCart=new ArrayList<>();
								System.out.println("\t\tWELCOME "+c.getCustomerName().toUpperCase());
								System.out.println(""
										+ "1. View Products\n"
										+ "2. Search Product\n"
										+ "3.Add Product to Cart\n"
										+ "4. View Cart\n"
										+ "5. Remove Product from Cart\n"
										+ "6. Place Order\n"
										+ "7. View My Orders\n"
										+ "8. Cancel Order\n"
										+ "9. Logout\n"
							);
								System.out.print("Enter your choice: ");
								out = sc.nextInt();
								sc.nextLine();
								 switch (out)
							        {
							            case 1:
							                productService.viewProducts();
							                break;

							            case 2:
							                System.out.println("Search Product");
							                System.out.print("Enter Name Of Product ");
							                String prodName=sc.nextLine();
							                List<Product>prods=customerService.searchProductByName(prodName);
							                break;

							            case 3:
							                System.out.println("Add Product to Cart");
							                productService.viewProducts();
							                System.out.print("Enter Product Name: ");
							                String prdName=sc.nextLine();
							                try {
							                cartService.addToCart(prdName, sc,c);
							                }
							                catch(InsufficientStockException | ProductNotFoundException e)
							                {
							                	System.out.println(e.getMessage());
							                }
							                
							                
							                break;

							            case 4:
							                System.out.println("View Cart");
							               cartService.viewCart(c);
							                break;

							            case 5:
							                System.out.println("Remove Product from Cart");
							                System.out.print("Which product you want to remove from cart: ");
							                String prod=sc.nextLine();
							                cartService.removeCart(c,prod);
							                break;

							            case 6:
							                System.out.println("Place Order");
							                break;

							            case 7:
							                System.out.println("View My Orders");
							                break;

							            case 8:
							                System.out.println("Cancel Order");
							                break;

							            case 9:
							                System.out.println("Logout successful");
							            	
											out=9;
							                break;

							            default:
							                System.out.println("Invalid choice");
							                break;
							        }
							    }
							}
						
						else {
							System.out.println("Login failed");
						}
						break;
					case 3:
						System.out.println("Forget Password");
						System.out.print("Enter Customer Id:");
						String cid=sc.nextLine();
						System.out.println("Enter password: ");
						String password=sc.nextLine();
						customerService.forgetPassword(cid,password);
						break;
					case 4:
						System.out.println("TATA , BYE BYE");
						exit=4;
						break;

					default:
						break;
					}

				}
								
				
			}
			else if(choice == 3)
			{
				System.out.println("\t\t\nThank You, Visit Again!");
				break;
			}
			
		
		
		}
	}

}
