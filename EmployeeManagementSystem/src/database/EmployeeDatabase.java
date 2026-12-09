package database;
import java.util.*;

import model.Employee;

public class EmployeeDatabase {

	public  static Set<Employee> employees= new HashSet<>();
	
	public static Set<Employee> sortedEmployees=new TreeSet<>();
	
	EmployeeDatabase()
	{
		employees=new HashSet<>();
		this.sortedEmployees=new TreeSet<>();
		
	}
	
	public static boolean addEmployee(Employee e)
	{
		return employees.add(e) && sortedEmployees.add(e);
	}
	
}
