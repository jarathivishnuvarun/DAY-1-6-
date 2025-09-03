package com.codegnan.javafundamentals;

import java.util.Scanner;

public class Operators {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your age:");
		int age =sc.nextInt();
		String result = age>=18?"major":"minor";
		System.out.println(result);
		sc.close();

	}

}
