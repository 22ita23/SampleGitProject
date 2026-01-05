package com.main;

import java.util.Scanner;

/**
 * PS: The program will generate the first 10 numbers of the Tribonacci sequence (each term is the sum of the previous 
 * three).
 * Input: None; Output: [1, 1, 1, 3, 5, 9, 17, 31, 57, 105].
 */
public class TribonacciSequence {

	/**
	 * This method will print the first 10 numbers of the Tribonacci sequence.
	 */
	public static void printTribonacciSequence() {
		
		int size;
		Scanner scan = new Scanner(System.in);
		
		System.out.print("Enter the size of Tribonacci sequence: ");
		size = scan.nextInt();
		
		long[] series = new long[size];
		
		series[0] = 1;
		series[1] = 1;
		series[2] = 1;
		
		for (int i = 3; i < size; i++) {
			
			series[i] = series[i - 1] + series[i - 2] + series[i - 3];
		}
		
		System.out.print("The first 10 numbers of the Tribonacci sequence : ");
		for (int i = 0; i < size; i++) {
			System.out.print(series[i] + " ");
		}
		System.out.println();
		
		scan.close();
	}
	
	public static void main(String agrs[]) {
		
		printTribonacciSequence();
	}
}
