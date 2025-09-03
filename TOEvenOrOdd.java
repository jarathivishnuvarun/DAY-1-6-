package com.codegnan.javafundamentals;

import java.util.Scanner;

public class TOEvenOrOdd {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number:");
		int number = sc.nextInt();
		String Result = number%2==0?"Even Number":"Odd Number";
		System.out.println(Result);
		sc.close();

	}

}
