package com.codegnan.javafundamentals;

import java.util.Scanner;

public class SimpleInterest {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the principle Amount:");
		int Principle_Amount=scan.nextInt();
		System.out.println("Enter the Rate of Intrest:");
		int rate_of_interest=scan.nextInt();
		System.out.println("Enter the Time in years:");
		int years=scan.nextInt();
		int Simpleintrest = (Principle_Amount*rate_of_interest*years)/100;
		System.out.println("The Simple intrest is:"+Simpleintrest);
		int Total_Amount = Principle_Amount+Simpleintrest;
		System.out.println("This is the total Amount with intrest:"+Total_Amount);
		scan.close();
	}

}
