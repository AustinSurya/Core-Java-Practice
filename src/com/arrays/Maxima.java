package com.arrays;

public class Maxima {

	public static void main(String[] args) {

		int[][] a = { { 1, 11 }, { 2, 10 }, { 3, 9 }, { 2, 6 } };
		int start = 0;
		int end = 0;


		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a[i].length; j++) {
				if (j == 0) {
					start = a[i][j];
				}
				if (j == 1) {
					end = a[i][j];
				}
			}
			int ans = checkans(start, end, a);
			System.out.print(ans+" ");
		}
	}

	private static int checkans(int start, int end, int[][] a) {

		boolean checkstart = false;
		boolean checkend = false;

		for (int i = 0; i < a.length; i++) {

			for (int j = 0; j < a[i].length; j++) {

				if (j == 0) {
					if (a[i][j] > start) {
						checkstart = true;
					}
				}

				if (j == 1) {
					if (a[i][j] < end) {
						checkend = true;
					}
				}

			}

		}

		if (checkstart == true && checkend == true) {
			return 1;
			

		}
		return 0;

	}
}
