package com.langfundatmentals;

public class OperatorsPractice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int x = 2;int y =3;
		
		int z = x++ - --y -x +y - x-- + y--;
		
		System.out.println(z);
		
		int a = 0;
		int b =-1;
		
		int c = (a+b)- --a+(a+1)-b-- + x--;
		System.out.println(c);
	}

}
