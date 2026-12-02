package com.arrays;

public class CheckRange {
	
	static int[][] arr = {{1,2},{2,10},{3,9},{5,8}};

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		int start = 0;
		int end = 0;
		
		for(int i =0;i<arr.length;i++) {
			for(int j =0; j<arr[i].length;j++) {
				if(j==0) {
					start = arr[i][j];
				}
				if(j==1) {
					end = arr[i][j];
				}
			}
			int ans = checkrangeofarr(start,end);
			System.out.println(ans);
		}
	}

	private static int checkrangeofarr(int start, int end) {
		// TODO Auto-generated method stub
		
		boolean checkstart = false;
		boolean checkend = false;
		
		for(int i =0;i<arr.length;i++) {
			for(int j =0; j<arr[i].length;j++) {
				
				if(j==0) {
					if(arr[i][j]>start) {
						checkstart = true;
					}
				}
				
				if(j==1) {
					if(arr[i][j]<end) {
						checkend = true;
					}
				}
				
			}
			if (checkstart && checkend) {
			    return 1;
			}
			
			
			}
		
		return 0;
	}

}
