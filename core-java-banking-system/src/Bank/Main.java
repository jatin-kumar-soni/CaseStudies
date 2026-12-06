package Bank;

import java.util.Scanner;

import Bank.services.AccountService;

public class Main {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		AccountService.transfer(sc);
		
		
		

	}

}
