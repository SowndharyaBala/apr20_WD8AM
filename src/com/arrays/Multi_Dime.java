package com.arrays;

import java.util.Arrays;

public class Multi_Dime {

	public static void main(String[] args) {
		
		int[][] arr = {
				
				{1,2,3},
				{4,5,6},
				{7,8,9}
				
		};
		
		System.out.println(arr[0][1]);
		
		int[][]num =new int[2][3];
		num[0][0] = 78;
		num[0][1] = 6;
		num[0][2] = 67;
		num[1][2] = 8;
		System.out.println(Arrays.deepToString(num));
		

	}

}
