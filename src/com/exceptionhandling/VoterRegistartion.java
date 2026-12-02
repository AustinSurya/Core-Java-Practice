package com.exceptionhandling;

import java.util.Scanner;


class MinimumAgeException extends Exception {

}

class InvalidVoterIdException extends Exception {

	
	public InvalidVoterIdException(String s) {
		
		super(s);
	}
}

public class VoterRegistartion {

	String voterid;
	int age;
	String name;

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		VoterRegistartion voter1 = new VoterRegistartion();

		try {
			System.out.println("Enter voter Id ");
			voter1.voterid = sc.nextLine();
			
			System.out.println("Enter voter name ");
			voter1.name = sc.nextLine();
			
			System.out.println("Enter voter age ");
			voter1.age = sc.nextInt();

			if (voter1.voterid.length() < 6) {
				throw new InvalidVoterIdException("Invalid Voterid please enter valid id ");
			}

			if (voter1.age < 18) {
				throw new MinimumAgeException();
			}
			
			System.out.println("vote successfully captured");

		} catch (InvalidVoterIdException e) {
            System.out.println("Invalid Voterid please enter valid id ");
		}

		catch (MinimumAgeException e) {
			System.out.println("insufficient age, Only 18+ can vote ");
		}
		
		
	}

}
