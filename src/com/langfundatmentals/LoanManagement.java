package com.langfundatmentals;

public class LoanManagement {
	
	static int objcount = 0;
	{
		objcount++;
		System.out.println("User "+objcount+" created");
		System.out.println("----------------------------------");
		
	}

	String customerName;
	int loanAmt;
	float interest;
	int loantenure;

	float calculateinterest(int loanAmt, float interest) {

		float finalinterest = (loanAmt * (loantenure * 12) * interest) / 100;

		return finalinterest;

	}

	int calculateTotalAmt(float finalinterest) {

		int totalAmtPayable = (int) (loanAmt + finalinterest);

		return totalAmtPayable;

	}

	float calculateMontlyEMI(int totalAmtPayable, int loantenure) {

		float monthlyEMI = totalAmtPayable / (loantenure * 12);

		return monthlyEMI;

	}

	void displayLoanSummary(float finalinterest, int totalAmt, float emi) {

		System.out.println("Customer Name: "+ customerName);
		
		System.out.println("Loan Amount: " + loanAmt);
		System.out.println("Rate of Interest: "+ interest);
		System.out.println("Loan Tenure : "+ loantenure+" Year");
		System.out.println("Total Interest: " + finalinterest);
		System.out.println("Total Payable Amount: " + totalAmt);
		System.out.println("Montly EMI: " + emi);
		
		System.out.println("------------------------------------");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		LoanManagement user1 = new LoanManagement();

		user1.customerName = "john";
		user1.loanAmt = 10000;
		user1.loantenure = 1;
		user1.interest = 2.0f;

		float interestAmt = user1.calculateinterest(10000, 2.0f);
		int totalAmt = user1.calculateTotalAmt(interestAmt);
		float emi = user1.calculateMontlyEMI(totalAmt, 1);

		user1.displayLoanSummary(interestAmt, totalAmt, emi);
		
		LoanManagement user2 = new LoanManagement();

		user2.customerName = "Bunty";
		user2.loanAmt = 20000;
		user2.loantenure = 2;
		user2.interest = 3.0f;

		float interestAmt1 = user2.calculateinterest(user2.loanAmt, user2.interest);
		int totalAmt1 = user2.calculateTotalAmt(interestAmt1);
		float emi1 = user2.calculateMontlyEMI(totalAmt1, 1);

		user2.displayLoanSummary(interestAmt1, totalAmt1, emi1);
		
		
		

	}

}
