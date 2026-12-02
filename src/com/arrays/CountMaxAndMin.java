package com.arrays;

public class CountMaxAndMin {

	public static void main(String[] args) {
		
		int[] arr = {1,2,3,4,5,6,7};
		int count =0;
		 
		for(int a:arr) {
			if(a%2 == 0) {
				count++;
			}
		}
		System.out.println(count);
	}

}
