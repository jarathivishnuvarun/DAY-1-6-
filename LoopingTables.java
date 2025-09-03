package com.codegnan.javafundamentals;

import java.util.Scanner;

public class LoopingTables {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter a number for multiplication table:");
		int number =scan.nextInt();
		int i=0;
		while(i<=10) {
			i++;
			System.out.println(number + "x" + i + "="+ (number*i));
		}
		scan.close();
	}
}