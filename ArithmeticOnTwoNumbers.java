package com.codes;

import java.util.Scanner;

public class ArithmeticOnTwoNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 1st number");
		int first=sc.nextInt();
		System.out.println("Enter 2nd number");
		int sec=sc.nextInt();
		
		System.out.println("Addition of 2 Numbers is "+ (first+sec));
		System.out.println("Substraction of 2 Numbers is "+(first-sec));
		System.out.println("Multiplication of 2 Numbers is "+(first*sec));
		System.out.println("Division of 2 Numbers is "+(first/sec));

	}

}
