package com.codegnan.javafundamentals;

import java.util.Scanner;

public class TenitaryOperatorMaxNumber {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter num1 value:");
		int num1 = scan.nextInt();
		System.out.println("Enter num2 value:");
		int num2 = scan.nextInt();
		String result = num1>num2?"num1 is Greater":"num2 is greater";
		System.out.println(result);
		scan.close();
	}

}
