package com.codes;

import java.util.Scanner;

public class MultiplicationTable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number");
		int num=sc.nextInt();
		System.out.println("Table of "+num+" is");
		for(int i=1;i<=10;i++) {
			int a=num*i;
			System.out.println(a);
		}

	}

}
