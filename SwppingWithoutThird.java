package com.codes;

import java.util.Scanner;

public class SwppingWithoutThird {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 1st number");
		int a=sc.nextInt();
		System.out.println("Enter 2nd number");
		int b=sc.nextInt();
		
		System.out.println("Before Swpping ");
		System.out.println("a="+a);
		System.out.println("b="+b);
		
		a=a+b;
		b=a-b;
		a=a-b;
		
		System.out.println("After Swpping ");
		System.out.println("a="+a);
		System.out.println("b="+b);
		

	}

}
