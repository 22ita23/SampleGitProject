package com.main;
//import java.util.*;
//import java.math.*;
import com.packages.*;


/**
 * It is the simple program to generate new
 * @author kavin
 * {@docRoot}
 * @since 1.0
 */
public class HelloWorldApp {
	
	/**
	 * It is a method {@code main} to print "HelloWorld"
	 * and calls printNews method.
	 * 
	 * @param args
	 */
	public static void main(String[] args) {
		int num1 = 5, num2 = 25;
		Multiplication obj = new Multiplication();
		System.out.println(obj.Multiply(num1, num2));
		System.out.println("HelloWorld");
		printNews();
	}
	
	/**
	 * It is a method {@code printNews} to display news.
	 * @see printNews
	 * @return 1
	 */
	public static void printNews() {
//		Scanner scan = new Scanner(System.in);
//		int number = scan.nextInt();
//		float number1 = scan.nextFloat();
//		double number2 = scan.nextDouble();
//		BigDecimal number3 = new BigDecimal(3.14);
//		System.out.println(number);
//		System.out.println(number1);
//		System.out.println(number2);
//		System.out.println(number3);
		System.out.println("World is going to end!");

	}
	
}
