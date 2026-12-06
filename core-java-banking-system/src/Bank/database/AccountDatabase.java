package Bank.database;

import java.util.ArrayList;
import java.util.List;

import Bank.model.Account;

public class AccountDatabase {

	public static final List<Account> accounts= new ArrayList<>();
	static {
		accounts.add(new Account("SBI1234","Jatin",1000,2002));
		accounts.add(new Account("SBI567","Aman",500,1608));
		accounts.add(new Account("SBI9863","Suraj",400,0404));
	}
}
 