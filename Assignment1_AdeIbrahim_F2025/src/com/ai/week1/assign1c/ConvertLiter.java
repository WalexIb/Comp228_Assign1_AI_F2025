package com.ai.week1.assign1c;

import java.util.Scanner;

public class ConvertLiter {
public void ConvertLt() {
		
		/*
		 * @author AdewaleIbrahim
		 * 
		 * Logic for Converting Liters to gallons
		 * Formula: 1 liter = 0.264172 gallons
		 * 
		 */
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Enter volume in litters: ");
		double litters = scanner.nextDouble();
		
		double gallons = litters * 0.264172;
		
		System.out.printf("%.2f liters is equal to %.2f gallons.\n", litters, gallons);
		
		scanner.close();
		
}
		

}

