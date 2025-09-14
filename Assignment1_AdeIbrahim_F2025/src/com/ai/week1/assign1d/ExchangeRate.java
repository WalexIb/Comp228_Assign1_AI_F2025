package com.ai.week1.assign1d;

import java.util.Scanner;

public class ExchangeRate {
	public void ConvertCadToUsd() {
		
		/*
		 * @author AdewaleIbrahim
		 * 
		 * Logic for converting CAD to US Dollar at prevailing exchange rate
		 * 
		 */
		
		Scanner scanner = new Scanner(System.in);

        System.out.print("Enter amount in CAD: ");
        double cad = scanner.nextDouble();

        // Use fixed rate 
        double rateCadToUsd = 0.7224;

        double usd = cad * rateCadToUsd;

        System.out.printf("%.2f CAD is equal to %.2f USD.%n", cad, usd);

        scanner.close();
		

	}

}
