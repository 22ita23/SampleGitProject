package com.main;

import java.util.Scanner;


/**
 * PS: The program is to classify the traffic signal color action.
 * Input: color; Output: red -> Stop, yellow -> ready, green -> Go.
 */
public class TrafficSignalAction {

	/**
	 * This method will show the action of traffic signal.
	 */
	public static void trafficSignalShows() {
		
		String color;
		Scanner scan = new Scanner(System.in);
		
		System.out.print("Enter traffic signal color : ");
		color = scan.nextLine();
		
		switch (color) {
		case "red" :
			System.out.println("Stop");
			break;
		case "yellow":
			System.out.println("Ready");
			break;
		case "green":
			System.out.println("Go");
			break;
		default:
			System.out.println("Enter correct color.");
		}
		
		scan.close();
	}
	
	public static void main(String agrs[]) {
		
		trafficSignalShows();
	}
}
