package com.control;

public class Break {

	public static void main(String[] args) {
		
//		for(int i = 2; i <= 8; i++) {
//			
////			if(i % 2 != 0) {
////				System.out.println(i);
////			}
//			
//			if(i == 6) {
//				break;
//			}
//			System.out.println(i);
//			
//		}
		
		
	outerloop : 	for(int i = 1; i<4; i++) {
		
	innerloop :		   for(int j = 1 ; j<4;j++) {
							if(j == 2) {
								break outerloop;
							}
				
				System.out.println("rows : " + i + " Col : " + j);
			}
		}
		
	}

}

//rows : 1 , col 1
//rows : 2 ; col 1
//rows :3 : col 1

//row 1, col 1

//2          
//4
//6
//8


//2
//3
//4
//5