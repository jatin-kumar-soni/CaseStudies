package model;

/**
 * This is  model class of customer , which define how a customer look like 
 */

public class Customer 
{
	private String customerName;
	private String customerId;
	private String email;
	private String mobile;
	private String address;
	private String password;
	public Customer(String password,String customerName, String customerId, String email, String mobile, String address) {
		super();
		this.password=password;
		this.customerName = customerName;
		this.customerId = customerId;
		this.email = email;
		this.mobile = mobile;
		this.address = address;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public String getCustomerId() {
		return customerId;
	}
	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getMobile() {
		return mobile;
	}
	public void setMobile(String mobile) {
		this.mobile = mobile;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	@Override
	public boolean equals(Object o)
	{
		Customer c=(Customer)o;
		return this.customerId.equals(c.customerId);
	}
	@Override
	public int hashCode()
	{
		return this.getCustomerId().hashCode();
	}
	
	
	
	
}
