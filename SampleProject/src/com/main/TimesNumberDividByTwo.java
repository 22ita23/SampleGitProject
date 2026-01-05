package com.main;

import java.util.Scanner;


/**
 * PS: Take a positive integer as input, keeps dividing the number by 2 until the result becomes 1, and then displays 
 * how many divisions were performed.
 * Input: number; Output: 3 --> 8, 4 --> 16.
 */
public class TimesNumberDividByTwo {

	public static void countTimesNumberDivids() {
		
		int number, timesDividsByTwo = 0;
		Scanner scan = new Scanner(System.in);
		
		System.out.print("Enter the number: ");
		number = scan.nextInt();
		
		while (number != 1) {
			number /= 2;
			timesDividsByTwo++;
		}
		
		System.out.println("The divisions were performed : " + timesDividsByTwo + " times.");
		
		scan.close();
	}
	
	public static void main(String[] agrs) {
		
		countTimesNumberDivids();
	}
}
