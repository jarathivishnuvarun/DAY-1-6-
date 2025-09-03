package com.codegnan.javafundamentals;

import java.util.Scanner;

public class TenitaryOperatorVoting {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter you age:");
		int age =scan.nextInt();
		String Result = age>=18? "Right to vote":"Not Right to vote";
		System.out.println(Result);
		scan.close();
	}

}
