package com.arrays;

public class KthLargest {

	public static void main(String[] args) {
		int k = 2;
		int[] arr = {7,2,10,5,20,1,8};
		int large = Integer.MAX_VALUE;
		
		for(int i = 1;i<k;i++) {
			int max = Integer.MIN_VALUE;
			if(arr[i]>max) {
				max = arr[i];
			}
			large = max;
		}
		System.out.println("Kth Maximum is : "+large);
	}

}
