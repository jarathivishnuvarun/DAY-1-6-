package com.codegnan.javafundamentals;

import java.util.Scanner;

public class TODivisionNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int number= sc.nextInt();
		String r = number%3==0&number%5==0?"Disible by both ":"Not Divisible by both";
		System.out.println(r);
		sc.close();
	}

}
