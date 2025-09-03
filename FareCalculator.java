package com.codegnan.javafundamentals;

import java.util.Scanner;

public class FareCalculator {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Kilometer Travelled:");
		int km = sc.nextInt();
		
		double Fare = (km<=2)?50
				:(km<=10)?(50+(km-2)*15)
						:(50+(8*15)+(km-10)*10);
		Fare=(km>20)?Fare*0.95:Fare;
		System.out.println("Total fare:"+Fare);
		sc.close();
	}

}
