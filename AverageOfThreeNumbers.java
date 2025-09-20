package com.codes;

import java.util.Scanner;

public class AverageOfThreeNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 1st number");
		int first=sc.nextInt();
		System.out.println("Enter 2nd number");
		int sec=sc.nextInt();
		System.out.println("Enter 3rd number");
		int third=sc.nextInt();
		
		int sum=first+sec+third;
		System.out.println("Average of 3 Numbers is "+sum/3);

	}

}
