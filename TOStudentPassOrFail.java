package com.codegnan.javafundamentals;

import java.util.Scanner;

public class TOStudentPassOrFail {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter marks of a student:");
		int marks = sc.nextInt();
		String Result = marks>=35?"pass":"fail";
		System.out.println(Result);
		sc.close();

	}

}
