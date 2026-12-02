package com.arrays;

import java.util.Random;
import java.util.Scanner;

public class GuessRandomNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Random rdnum = new Random();
		int num = rdnum.nextInt(1,11);
		
		for(int tryy = 1; tryy<=3;tryy++) {
			Scanner sc = new Scanner(System.in);
			
			System.out.println("guess number ");
			int guessnumber = sc.nextInt();
			
			if(num == guessnumber) {
				System.out.println("congrats you guessed it");
				break;
			}else {
				if(tryy != 3)
				System.out.println("wrong guess: Try again");
				else
					System.out.println("Game over : Better luck next time");
			}
		}

	}

}
