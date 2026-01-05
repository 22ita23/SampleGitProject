package com.main;

import java.util.Scanner;


/**
 * PS: The program is to multiply two matrix and display the result.
 * Input: (3, 3) A -> [[1, 2, 3], [4, 5, 6], [7, 8, 9]], B -> [[9, 8, 7], [6, 5, 4], [3, 2, 1]]. 
 * Output:  [[30, 24, 18], [84, 69, 54], [138, 114, 90]]
 */
public class MatrixMultiplication {

	public static void multiplyMatrix() {
		
		int row, column;
		Scanner scan = new Scanner(System.in);
		
		System.out.print("Enter the number of rows: ");
		row = scan.nextInt();
		System.out.print("Enter the number of columns: ");
		column = scan.nextInt();
		
		int[][] matrix1 = new int[row][column];
		int[][] matrix2 = new int[row][column];
		int[][] result = new int[row][column];
		
		System.out.print("Enter the values of Matrix one : ");
		for (int i = 0; i < row; i++) {
			for (int j = 0; j < column; j++) {
				matrix1[i][j] = scan.nextInt();
			}
		}
		System.out.print("Enter the values of Matrix two : ");
		for (int i = 0; i < row; i++) {
			for (int j = 0; j < column; j++) {
				matrix2[i][j] = scan.nextInt();
			}
		}
		
		for (int i = 0; i < row; i++) {
			for (int j = 0; j < column; j ++) {
				for (int k = 0; k < column ; k++) {
					result[i][j] += matrix1[i][k] * matrix2[k][j]; 
				}
			}
		}
		
		System.out.println("Multiplication result of two matries is: ");
		for (int i = 0; i < row; i++) {
			
			for (int j = 0; j < column; j++) {
				
				System.out.print(result[i][j] + " ");
			}
			System.out.println();
		}
		
		scan.close();
	}
	
	public static void main(String[] agrs) {
		
		multiplyMatrix();
	}
	
}
