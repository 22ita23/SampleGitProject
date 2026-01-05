package com.main;

import java.util.Scanner;


/**
 * PS: The program is to classify the year based on millennium, century, leap, or ordinary year.
 * Input: year; Output: statement.	
 * @author Kavin.T
 * @since 1.0
 */
public class ClassifyYears {

	/**
	 * This method will classify years and display what is the year denotes.
	 */
	public static void checkAndClassifyYear() {
		
		int year;
		Scanner scan = new Scanner(System.in);
		
		System.out.print("Enter the year: ");
		year = scan.nextInt();
		
		if (year % 1000 == 0) {
			
			System.out.println("It is millennium year");
			if (year % 400 == 0) {
				System.out.println("It also leap year.");
			}
		}
		else if (year % 100 == 0) {
				
			System.out.println("It is Century year.");
			if (year % 400 == 0) {
				System.out.println("It also leap year.");
			}
		}
		else if (year % 4 == 0){
			
			System.out.println("It is leap year.");
		}
		else {
			
			System.out.println("It is ordinary year.");
		}
		
		scan.close();
	}
	
	public static void main(String agrs[]) {
		
		checkAndClassifyYear();
	}
}
