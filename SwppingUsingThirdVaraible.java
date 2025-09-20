package com.codes;

import java.util.Scanner;

public class SwppingUsingThirdVaraible {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int temp=0;
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 1st number");
		int first=sc.nextInt();
		System.out.println("Enter 2nd number");
		int sec=sc.nextInt();
		
		System.out.println("Before Swpping ");
		System.out.println("First "+first);
		System.out.println("Second "+sec);
        
		temp=first;
		first=sec;
		sec=temp;
		System.out.println("After Swpping ");
		System.out.println("First "+first);
		System.out.println("Second "+sec);

	}

}
