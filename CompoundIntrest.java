package com.codegnan.javafundamentals;

import java.util.Scanner;

public class CompoundIntrest {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Principle Amount:");
		double PI =sc.nextDouble();
		System.out.println("Enter the Time in years:");
		double Time = sc.nextDouble();
		System.out.println("Enter the rate of interest: ");
		double RI=sc.nextDouble();
		System.out.println("Enter compunded Annually:");
		double n=sc.nextDouble();
		double Amount=PI * Math.pow((1 + (RI / (100 * n))), n * Time);
		double compoundintrest = Amount-PI;
		System.out.println("The compound Intrest is :"+compoundintrest);
		System.out.println("The Total Amount:"+Amount);

	}

}
