package com.main;

import java.util.Scanner;


/**
 * The program is to check and print factorial 
 * of number.
 * @author Kavin.T
 * @since 1.0
 */
public class FactorialOfNumber {

	/**
	 * This method will print factorial of
	 * number.
	 */
	public static void printFactorial() {
		
		Scanner scan = new Scanner(System.in);
		
		System.out.print("Enter the number to find its factorial : ");
		int number = scan.nextInt();
		
		int factorialOfNumber = 1;
		
		for (int i = 1; i <= number; i++) {
			factorialOfNumber *= i;
		}
		
		if (number > 0) {
			System.out.println("Factorial of " + number + " is : " + factorialOfNumber);
		}
		else {
			System.out.println("Factorial of " + number + " is : not possible.");
		}
		
		scan.close();
	}
	
	public static void main(String agrs[]) {
		
		printFactorial();
	}
}
