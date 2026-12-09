package Application;

import java.util.Scanner;

import Service.EmployeeService;
import database.EmployeeDatabase;
import model.Employee;

public class EmployeeApplication {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		while (true) {
			System.out.println("===== EMPLOYEE MANAGEMENT SYSTEM =====\n" + "\n" + "1. Add Employee\n"
					+ "2. Remove Employee\n" + "3. Search Employee\n" + "4. Update Employee\n"
					+ "5. Display All Employees\n" + "6. Display Sorted Employees\n" + "7. Total Employee Count\n"
					+ "8. Exit\n" + "\n" + "Enter your choice:");
			int choice = sc.nextInt();
			sc.nextLine();
			switch (choice) {
			case 1:
				employeeDetails(sc);
				break;
			case 2:
				System.out.print("Enter empId: ");
				String empId = sc.nextLine();
				EmployeeService.removeEmployee(empId);
				break;
			case 3:
				System.out.print("Enter empId: ");
				String emp_Id = sc.nextLine();
				String result = EmployeeService.search(emp_Id) != null ? "Found" : "Not Found";
				if(result.equals("Found") == true)
				{
					System.out.println(result);
					
				}
				else {
					System.out.println(result);
					
				}
				break;
			case 4:
				EmployeeService.updateEmplpoyee(sc);
				break;
			case 5:
				if(EmployeeDatabase.employees.size() > 0)
				{
					for (Employee e : EmployeeDatabase.employees) {
						e.disp();
					}
				}
				else {
					System.err.println("No Employees are joined yet!!");
				}
				break;
			case 6:
				if(EmployeeDatabase.employees.size() > 0)
				{
					for (Employee e : EmployeeDatabase.sortedEmployees) {
						e.disp();
					}
				}
				else {
					System.err.println("No Employees are joined yet!!");
				}
				break;
			case 7:
				System.out.println("Total employee: " + EmployeeDatabase.employees.size());
				break;
			case 8:
				System.exit(0);
			default:
				break;
			}
		}

	}

	public static void employeeDetails(Scanner sc) {

		System.out.print("Enter empId: ");
		String empId = sc.nextLine();
		while (EmployeeService.searchforEmpId(empId) != null) {
			System.err.println("This Emp Id is already present! Unable to add please try different one" + "thank you");
			empId = null;
			System.out.print("Enter empId: ");
			empId = sc.nextLine();
		}
		System.out.print("Enter emp name: ");
		String empName = sc.nextLine();
		System.out.print("Enter emp DepartMent: ");
		String empDepartment = sc.nextLine();
		System.out.print("Enter emp Salary: ");
		double empSalary = sc.nextDouble();
		Employee e = new Employee(empId, empName, empDepartment, empSalary);
		EmployeeDatabase.addEmployee(e);
		sc.nextLine();

	}

}
