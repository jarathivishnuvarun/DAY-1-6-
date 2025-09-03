package com.codegnan.javafundamentals;

import java.util.Scanner;

public class TOPositiveOrNegitive {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter the number:");
		int number = sc.nextInt();
		String result = number > 0 ? "Positive Number":"Negitive Number";
		System.out.println(result);
		sc.close();

	}

}
