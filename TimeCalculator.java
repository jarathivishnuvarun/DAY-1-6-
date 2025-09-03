package com.codegnan.javafundamentals;

import java.util.Scanner;

public class TimeCalculator {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Time in 24 hours format: ");
		int hour = sc.nextInt();
		
		String Greating = (hour>=5&&hour<12)?"Good Morning"
				:(hour>12&&hour<=17)?"Good AfterNoon"
						:(hour>17&&hour<=22)?"Good Eveining"
								:"Good Night";
		System.out.println("Greatings:"+Greating);
		sc.close();
		
	}

}
