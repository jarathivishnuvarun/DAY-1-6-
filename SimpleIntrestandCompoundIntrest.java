package com.codegnan.javafundamentals;

import java.util.Scanner;

public class SimpleIntrestandCompoundIntrest {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the Principle Amount:");
		double P =scan.nextDouble();
		System.out.println("Enter the rate of Intrest:");
		double R = scan.nextDouble();
		System.out.println("Enter the time(in months):");
		double months = scan.nextDouble();
	    double T = months/12;
	    System.out.println("Enter compounded annually:");
	    int n = scan.nextInt();
	    double Simpleintrest = (P*R*T)/100;
	    double A_SI = P + Simpleintrest;
	    int Rounded_A_SI = (int)A_SI;
	    int Rounded_SI = (int)Simpleintrest;
	    double Amount=P * Math.pow((1 + (R / (100 * n))), n * T);
	    double compoundintrest = Amount-P;
	    int Rounded_CI = (int)compoundintrest;
	    int Rounded_TA = (int)Amount;
	    System.out.println("Simple intrest:"+Rounded_SI);
	    System.out.println("total amount of Simple Intrest:"+Rounded_A_SI);
	    System.out.println("Compound intrest:"+Rounded_CI);
	    System.out.println("Total Amount of Compound Intrest:"+Rounded_TA);
	    scan.close();
	}
}
