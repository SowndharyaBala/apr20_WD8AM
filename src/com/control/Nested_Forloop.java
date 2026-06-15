package com.control;

public class Nested_Forloop {

	public static void main(String[] args) {
		
//		for(int rows = 1; rows < 3; rows++ ) {
//						
//			for(int col = 1; col < 4; col++) {
//				System.out.println("rows : " + rows + " columns : " + col);
//			}
//		}
		
		
		for(int rows = 1 ; rows <= 3; rows ++) {
			
			for(int j = 1; j <= rows ; j++ ) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}

}

//rows: 1
//columns : 1
//columns : 2
//columns : 3

//rows : 2
//columns : 1
//columns : 2
//columns : 3

//1  2  3
//1  2  3


//inverted triangle
//* * * * *        
//* * * * 
//* * *
//* *
//*


//*          
//* *    
//* * *
//* * * *
//* * * * *       




