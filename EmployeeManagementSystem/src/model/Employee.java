package model;

public class Employee implements Comparable<Employee> {
	private String empId;
	private String empName;
	private String empDepartment;
	private double empSalary;
	public Employee(String empId, String empName, String empDepartment, double empSalary) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.empDepartment = empDepartment;
		this.empSalary = empSalary;
	}
	public String getEmpId() {
		return empId;
	}
	public void setEmpId(String empId) {
		this.empId = empId;
	}
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public String getEmpDepartment() {
		return empDepartment;
	}
	public void setEmpDepartment(String empDepartment) {
		this.empDepartment = empDepartment;
	}
	public double getEmpSalary() {
		return empSalary;
	}
	public void setEmpSalary(double empSalary) {
		this.empSalary = empSalary;
	}
	public void disp()
	{
		System.out.println("\n-------**----------**---------\n");
		System.out.println("Employee Id: "+this.getEmpId());
		System.out.println("Employee Name: "+this.getEmpName());
		System.out.println("Employee Department: "+this.empDepartment);
		System.out.println("Employee Salary: "+this.getEmpSalary());
	}
	@Override
	public boolean equals(Object obj)
	{
		Employee e= (Employee)obj;
		return this.empId.equals(e.empId);
		
	}
	@Override
	public int hashCode()
	{
		return this.empId.hashCode();
	}
	@Override
	public int compareTo(Employee j)
	{
		return this.empId.compareTo(j.empId);
	}

}
