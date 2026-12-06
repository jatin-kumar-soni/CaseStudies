package Bank.model;

public class Account {
	private String name;
	private String accountNumber;
	private double balance;
	private int pin;
	public Account(String accountNumber,String name,double balance,int pin)
	{
		this.accountNumber=accountNumber;
		this.name=name;
		this.balance=balance;
		this.pin=pin;
	}
	public void setName(String name)
	{
		this.name=name;
	}
	public String getName()
	{
		return this.name;
	}
	public void setAccountNumber(String accNo)
	{
		this.accountNumber=accNo;
	}
	public String getAccountNumber()
	{
		return this.accountNumber;
	}
	public void setBalance(double bal)
	{
		this.balance=bal;
	}
	public double getBalance()
	{
		return this.balance;
	}
	public void setPin(int pin)
	{
		this.pin=pin;
	}
	
	public int getPin()
	{
		return this.pin;
	}

}
