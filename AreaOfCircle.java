package com.codegnan.javafundamentals;
import java.util.Scanner;

public class AreaOfCircle {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the radius:");
		int radius=s.nextInt();
		double area=3.14*radius*radius;
		System.out.println("Area of circle is :"+area);
		s.close();
	}

}
