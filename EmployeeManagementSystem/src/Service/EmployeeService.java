package Service;

import java.util.Scanner;

import database.EmployeeDatabase;
import model.Employee;

public class EmployeeService {

	public static void  updateEmplpoyee(Scanner sc)
	{
		try {
			System.out.print("Enter Emp Id: ");
			String empId=sc.nextLine();
			Employee emp = search(empId);
			if(emp==null)
			{
				System.out.println("Not Found");
				return;
			}
			System.out.println("What do you want to update?");
			System.out.println("1. Name\n2.Department\nEnter Your Choice: ");
			int choice=sc.nextInt();
			sc.nextLine();
			switch (choice) {
			case 1:
				System.out.print("Enter Your Name: ");
				String name=sc.nextLine();
				emp.setEmpName(name);
				System.out.println("Name is updated successfully");
				break;
			case 2:
				System.out.print("Enter Your Department: ");
				String dept=sc.nextLine();
				emp.setEmpDepartment(empId);
				System.out.println("Department is updated successfully");

			default:
				break;
			}
			
		}
		catch(NullPointerException e){
			System.out.println("Emp Id should not be null ");
			e.printStackTrace();
		}
	}
	public static boolean removeEmployee(String empId)
	{
		Employee find=search(empId);
		if(find!=null)
		{
			EmployeeDatabase.employees.remove(find);
			EmployeeDatabase.sortedEmployees.remove(find);
			return true;
		}
		return false;
		
	}
	
	public static Employee searchforEmpId(String empId)
	{
		try {
			for(Employee e : EmployeeDatabase.employees)
			{
				
				if(e.getEmpId().equals(empId)) {
					
					return e;
				}
			}
			System.out.println("First time Employee Id Created!!");

			
		}
		catch(NullPointerException e)
		{
			System.out.println("empId should be written correctly");
			e.printStackTrace();
		}
		return null;
	}
	public static Employee search(String empId)
	{
		try {
			for(Employee e : EmployeeDatabase.employees)
			{
				
				if(e.getEmpId().equals(empId)) {
					System.out.println("Yay! Found");
					return e;
				}
			}
			//System.out.println("Not Found!!");

			
		}
		catch(NullPointerException e)
		{
			System.out.println("empId should be written correctly");
			e.printStackTrace();
		}
		return null;
	}
	public static boolean login(Scanner sc)
	{
		try {
			System.out.println("Enter Login Details...");
			String empId=sc.nextLine();
			if(search(empId)!=null)
			{
				System.out.println("Login SuccessFull");
				return true;
			}

			
		}
		catch(NullPointerException e)
		{
			System.out.println("empId should be written correctly");
			e.printStackTrace();
		}
		return false;
	}

}
