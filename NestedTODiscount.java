package com.codegnan.javafundamentals;

import java.util.Scanner;

public class NestedTODiscount {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Student marks:");
		int marks =sc.nextInt();
		
		char Grade = (marks>=90)?'O':(marks>=80)?'S':(marks>=70)?'A':(marks>=60)?'B':(marks>=50)?'C':(marks>=40)?'D':(marks>=35)?'E':'F';
		System.out.println("The Student Grade is:"+Grade);
		sc.close();
	}
}
