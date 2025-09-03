package com.codegnan.javafundamentals;

import java.util.Scanner;

public class Pattern4 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the n value:");
		int n = sc.nextInt();
		
		for(int i=0;i<n;i++) {
			for(int j=0;j<n-i-1;j++) {
				System.out.print(" ");
				
			}
			for(int m=0;m<i+1;m++) {
					System.out.print("* ");
				}
				System.out.println();
		}
		sc.close();

	}

}
