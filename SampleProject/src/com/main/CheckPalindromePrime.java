package com.main;

import java.util.Scanner;


/**
 * PS: Check if a number is a palindrome prime (example: 131).
 * Input: number; Output: "Rare Prime" or "not".
 */
public class CheckPalindromePrime {

	/**
	 * This method will check number is prime or not 
	 * @param number
	 * @return boolean
	 */
	public static boolean checkPrime(long number) {
		
		for (long i = 2; i < number; i++) {
			
			if (number % i == 0) {
				return false;
			}
		}
		return true;
	}
	
	/**
	 * This method will check number is palindrome or not 
	 * @param number
	 * @return boolean
	 */
	public static boolean checkPalindrome(long number) {
		
		long duplicateNumber = number, reversedNumber = 0;
		
		while (duplicateNumber > 0) {
			reversedNumber *= 10;
			reversedNumber += (duplicateNumber % 10);
			duplicateNumber /= 10;
		}
		if (reversedNumber == number) {
			return true;
		}
		return false;
	}
	
	/**
	 * This method is check number is rare prime or not.
	 */
	public static void verifyPalindromePrime() {
		
		long number;
		Scanner scan = new Scanner(System.in);
		
		System.out.print("Enter the number : ");
		number = scan.nextLong();
		
		if (checkPalindrome(number) && checkPrime(number)) {
			
			System.out.println("The number is rare prime.");
		}
		else {
			
			if (checkPalindrome(number)) {
				System.out.println("The number is palidrome.");
			}
			else if (checkPrime(number)) {
				System.out.println("The number is prime.");
			}
			else {
				System.out.println("The number is not palindrome or prime.");
			}
		}
		
		scan.close();
	}
	
	public static void main(String agrs[]) {
		
		verifyPalindromePrime();
	}
}
