package com.codegnan.assignment11;

public class Pattern1 {

	public static void main(String[] args) {
		int rows = 4;
		for (int i = 0; i < rows; i++) {
			for (int j=0 ; j < i * 2; j++) {
				System.out.print(" ");				
			}
			for( int k = 0; k < rows - i; k++) {
				System.out.print("* ");
				}
			System.out.println();
		}
	}

}
