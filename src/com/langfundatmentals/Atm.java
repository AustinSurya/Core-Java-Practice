package com.langfundatmentals;

public class Atm {
	
	{
		System.out.println("-----------------------------------");
	}

	static String bankname = "Vcube";

	Long AccountNumber;
	int balance;

	void deposite(int amt) {
		System.out.println("balance of ACC.NO: "+AccountNumber+" before deposite is "+balance);
		balance = balance + amt;
		
		checkbalance("deposite");
	}

	void withdraw(int amt) {
		System.out.println("balance of ACC.NO: "+AccountNumber+" before withdraw is "+balance);
		balance = balance - amt;
		checkbalance("withdraw");
	}

	void checkbalance(String transaction) {
		System.out.println("updated balance of ACC.NO: "+AccountNumber+" after "+transaction+" "+balance);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Atm user1 = new Atm();

		user1.AccountNumber = 12456387564L;
		user1.balance = 10000;
		
		user1.deposite(10000);
		user1.withdraw(5000);

		Atm user2 = new Atm();

		user2.AccountNumber = 22456387564L;
		user2.balance = 20000;
		
		user2.deposite(10000);
		user2.withdraw(5000);

	}

}
