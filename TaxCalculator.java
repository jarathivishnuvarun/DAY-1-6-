package com.codegnan.javafundamentals;

import java.util.Scanner;

public class TaxCalculator {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Salary of a employee:");
		double salary = sc.nextDouble();
		
		double Tax = (salary<300000)?salary*0.05
					:(salary<=1000000)?salary*0.10
					:(salary<=2000000)?salary*0.15
							:salary*0.20;
		double Bonus = (salary>2000000)?Tax*0.01:0;
		double NetSalary = salary-Tax+Bonus;
		
		System.out.println("Salary:"+salary);
		System.out.println("Tax on salary:"+Tax);
		System.out.println("Bonus on salary:"+Bonus);
		System.out.println("Net Salary after Tax deduction:"+NetSalary);
		sc.close();
	}

}
