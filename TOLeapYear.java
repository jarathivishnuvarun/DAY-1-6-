package com.codegnan.javafundamentals;

import java.util.Scanner;

public class TOLeapYear {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the year:");
		int year =sc.nextInt();
		String RESULT= year%4==0?"Leap year":"not a Leap year";
		System.out.println(RESULT);
		sc.close();

	}

}
