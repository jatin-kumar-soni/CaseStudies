package Bank.services;

import java.util.*;

import Bank.database.AccountDatabase;
import Bank.model.Account;

public class AccountService {
	private Account account;
	private AccountDatabase accountDatabase;

	public static void transfer(Scanner sc) {
		try {

			Account sender=login(sc);
			System.out.println("Enter Reciver Details.... ");
			System.out.print("Enter AccountNumber: ");
			String accNo = sc.nextLine();
			Account find=search(accNo);
			if (find == null || find.getAccountNumber().equals(sender.getAccountNumber())) {
				System.err.println("Account doesNot exsist,Sorry for inconveince");
				return;
			}
			System.out.println("Account Holder name is "+find.getName());
			System.out.print("enter amount :");
			double amount=sc.nextDouble();
			double debitAmount=0;
			if(amount <= sender.getBalance())
			{
				debitAmount=sender.getBalance()-amount;
				sender.setBalance(debitAmount);
				System.out.println("Sender Available Balance: "+sender.getBalance());
			}
			else {
				System.err.println("Insufficent fund");
				System.exit(0);
			}
			double creditAmount=amount+find.getBalance();
			find.setBalance(creditAmount);
			System.out.println("Reciver Available Balance: "+ find.getBalance());
			
			
			System.out.println("----Transaction Successfully-----");
			System.out.println("\nHave A nice Day!\n");
			
			
			
		} catch (Exception e) {
			System.out.println("transcation failed");
			e.printStackTrace();
		}

	}
	public static Account login(Scanner sc)
	{
		System.out.println("-----Enter Login Details-------");
		System.out.println("Enter Account Number: ");
		String accNo = sc.nextLine();
		if(search(accNo)==null)
		{
			System.err.println("Account DoesNot Exisit");
			System.exit(0);
		}
		for(Account acc : AccountDatabase.accounts)
		{
			if(acc.getAccountNumber().equals(accNo))
			{
				System.out.print("Enter Pin:");
				
				int pin=sc.nextInt();
				sc.nextLine();
				if(acc.getPin() == pin)
				{
					System.out.println("Welcome "+acc.getName());
					return acc;
				}
				else {
					System.err.println("Invalid Pin");
					System.exit(0);
				}
			}
		}
		return null;
		
	}
	private static Account search(String accNo)
	{
		for(Account acc:AccountDatabase.accounts)
		{
			if(acc.getAccountNumber().equals(accNo))
			{
				return acc;
			}
		}
		return null;
	}
}
