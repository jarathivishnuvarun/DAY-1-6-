package com.codegnan.javafundamentals;

import java.util.Scanner;

public class StudentDetails {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the Student name:");
		String Sname=scan.nextLine();
		System.out.println("Enter the Student roll no:");
		int Srollno=scan.nextInt();
		System.out.println("Enter the Student age:");
		int Sage=scan.nextInt();
		System.out.println("Enter the Student Marks:");
		int Smarks=scan.nextInt();
		System.out.println("Enter the Student grade:");
		char Sgrade =scan.next().charAt(0);
		System.out.println("Student Details:");
		System.out.println(Sname);
		System.out.println(Srollno);
		System.out.println(Sage);
		System.out.println(Smarks);
		System.out.println(Sgrade);
	}

}
