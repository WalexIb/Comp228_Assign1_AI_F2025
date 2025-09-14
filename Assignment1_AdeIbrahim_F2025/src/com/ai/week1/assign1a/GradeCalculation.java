package com.ai.week1.assign1a;

import java.util.Scanner;

public class GradeCalculation {
	public void GradeCalc() {
		
		/*
		 * @author AdewaleIbrahim
		 * 
		 * Logic for grade calculation
		 */
	    
	    int marks[] = new int[7]; // Array to store marks of 7 subjects
	    int i;
	    float total = 0, avg;
	
	    try (Scanner scanner = new Scanner(System.in)) {
	        for (i = 0; i < 7; i++) {
	            // Take input for each subject
	            System.out.print("Enter Marks of Subject " + (i + 1) + ": ");
	            marks[i] = scanner.nextInt();
	            
	            // Add marks to total
	            total = total + marks[i];
	        }
	    }
	
	    // Calculating average of the marks
	    avg = total / 7;
	
	    // Output the average marks
	    System.out.println("The average marks are: " + avg);
	    
	    /*
	     * Grading logic based on the average score:
	     * A = 90 or above
	     * B = 80-89
	     * C = 60-79
	     * D = 40-59
	     * F = below 40 (Fail)
	     */
	
	    System.out.print("The student Grade is: ");
	    
	    if (avg >= 90) {
	        System.out.println("A");
	    } else if (avg >= 80 && avg < 90) {
	        System.out.println("B");
	    } else if (avg >= 60 && avg < 80) {
	        System.out.println("C");
	    } else if (avg >= 40 && avg < 60) {
	        System.out.println("D");
	    } else {
	        System.out.println("F");
	    }
    }
}
