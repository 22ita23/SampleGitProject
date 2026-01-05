package com.main;

import java.util.*;


/**
 * PS: Program to simulate rolling a dice until you get two consecutive sixes.
 * Input: none; Output: None;
 */
public class ThrowDices {

	public static void rolldices() {
		
		int previousNumber, currentNumber, count = 0;
		Random rand = new Random();
		
		previousNumber = rand.nextInt(6) + 1;
		
		while (true) {
			
			currentNumber = rand.nextInt(6) + 1;
			count++;
			if(currentNumber == 6 && previousNumber == 6) {
				
				System.out.println("It take "  + count + " time complete");
				break;
			}
			
			previousNumber = currentNumber;
		}
	}
	
	public static void main(String[] agrs) {
		
		rolldices();
	}
}
