package com.ai.week1.assign1b;

import java.util.Scanner;

public class ConvertMile {
	public void ConvertMl() {
		
		/*
		 * @author AdewaleIbrahim
		 * 
		 * Logic for Converting Miles to Kilometers
		 * Formula: 1 miles = 1.60934 kilometers
		 * 
		 */
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Enter distance in miles: ");
		double miles = scanner.nextDouble();
		
		double kilometers = miles * 1.60934;
		
		System.out.printf("%.2f miles is equal to %.2f kilometers.\n", miles, kilometers);
		
		scanner.close();
		
	}

}
