package com.langfundatmentals;

import java.util.Scanner;

public class Operator {

	static void c(int[] a) {
		for (int i = 0; i < a.length - 1; i++) {
			a[i] = a[i] + a[i + 1];
			a[i + 1] = a[i] - a[i + 1];
		}
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int a = sc.nextInt();
		String b = sc.nextLine();
		String s = sc.nextLine();

		System.out.println(s);
		System.out.println(a);
		
		for(long l = 10; l<=100; l++) {
			System.out.println(l);
		}

	}

	private static void show() {
		// TODO Auto-generated method stub

	}

}
