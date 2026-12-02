package com.arrays;

public class MoveNegativesNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arr = { 7, -2, 4, 5, -3, -1, 0 };

		int start = 0;
		int end = 0;

		for (int i = 0; i < arr.length - 1; i++) {

			if (arr[end] > 0) {
				end++;
			}
			else {
				int temp = arr[start];
				arr[start] = arr[end];
				arr[end] = temp;
				start++;
				end++;
			}

		}

		for (int a : arr) {
			System.out.print(a + " ");
		}

	}

}
