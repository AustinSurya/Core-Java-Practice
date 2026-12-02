package com.oops;

public class BankUser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		BankAccount user1 = new BankAccount();
		
		user1.setAccountHolderName("Austin");
		user1.setBalance(22200.0);
		
		System.out.println(user1.getAccountHolderName());
		System.out.println(user1.getBalance());
	}

}
