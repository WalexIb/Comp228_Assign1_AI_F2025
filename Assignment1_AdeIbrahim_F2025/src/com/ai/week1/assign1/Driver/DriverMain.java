package com.ai.week1.assign1.Driver;

import java.util.Scanner;

import com.ai.week1.assign1a.GradeCalculation;
import com.ai.week1.assign1b.ConvertMile;
import com.ai.week1.assign1c.ConvertLiter;
import com.ai.week1.assign1d.ExchangeRate;

public class DriverMain {

    public static void main(String[] args) {

        /*
         * @author AdewaleIbrahim
         * 
         * This code will do the following:
         * a. Calculates grades for the courses 
         * b. Converts Miles to Kilometers
         * c. Converts liters to gallons.
         * d. Exchange rate calculation to convert CAD to USD
         */

        // Create Objects
        GradeCalculation gc = new GradeCalculation();
        ConvertMile ml = new ConvertMile();
        ConvertLiter lt = new ConvertLiter();
        ExchangeRate er = new ExchangeRate();

        // Display menu 
        System.out.println("Select conversion type:");
        System.out.println("1. Calculate Grades");
        System.out.println("2. Convert Miles to Kilometers");
        System.out.println("3. Convert Liters to Gallons");
        System.out.println("4. Convert CAD to USD");

        try (Scanner sc = new Scanner(System.in)) {
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Doing Grade Calculation...");
                    gc.GradeCalc();
                    break;

                case 2:
                    System.out.println("Converting Miles to Kilometers...");
                    ml.ConvertMl();
                    break;

                case 3:
                    System.out.println("Converting Liters to Gallons...");
                    lt.ConvertLt();
                    break;

                case 4:
                    System.out.println("Converting CAD to USD...");
                    er.ConvertCadToUsd();
                    break;

                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 4.");
            }
            
        }
        
    }
}