package com.arrays;

public class FindLargest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[] = {1,2,3,4,5,6,7};
		
		int largest = a[0];
		
		for(int i =0 ; i<a.length;i++) {
			if(largest < a[i]) {
				largest = a[i];
			}
		}
		System.out.println(largest);

	}

}
