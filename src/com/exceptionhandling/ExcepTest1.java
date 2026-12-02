package com.exceptionhandling;

import java.util.Scanner;

public class ExcepTest1 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		String name = "Veera";
		String name1 = null;

		int studentsmarks[] = new int[n];

		try {

			int sumofallsubjects = 10;
			int avg = sumofallsubjects / n;

		} catch (ArithmeticException e) {
			System.out.println("No Marks are Available");
		}

		try {
			System.out.println(studentsmarks[n + 1]);
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("You are trying to acess invalid index");
		}
		try {

			System.out.println(name.charAt(10));

		} catch (StringIndexOutOfBoundsException e) {
			System.out.println("you are trying to acess invalid index");
		}
		
		try {
			
			System.out.println(name1.charAt(10));
			
		} catch (NullPointerException e) {
			
		}

	}
}
