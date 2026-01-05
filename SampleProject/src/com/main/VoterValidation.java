package com.main;

import java.util.Scanner;


/**
 * PS: The program is to check person is valid voter or not.
 * Input: age; Output: statement; TC: out of range(0, 120): -4, 250,
 * Condition value (<18, =18, >18): 11, 18, 25.
 */
public class VoterValidation {

	/**
	 * This method will Display whether the person is valid 
	 * voter or not.
	 */
	public static void checkVoterAge() {
		
		int age;
		Scanner scan = new Scanner(System.in);
		
		System.out.print("Enter your age : ");
		age = scan.nextInt();
		
		if (age < 0 || age > 120) {
			System.out.println("Please enter valid age to check.");
		}
		else if (age >= 18) {
			System.out.println("The person is valid voter.");
		}
		else {
			System.out.println("The person is not valid voter.");
		}
		
		scan.close();
	}
	
	public static void main(String[] agrs) {
		
		checkVoterAge();
	}
}
