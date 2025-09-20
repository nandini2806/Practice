package com.codes;

import java.util.Scanner;

public class SmalletBetweenTwoNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 1st number");
		int first=sc.nextInt();
		System.out.println("Enter 2nd number");
		int sec=sc.nextInt();
		if(first>sec) {
			System.out.println(sec+" is Smallest number");
		}else {
			System.out.println(first+" is Smallest number");
		}


	}

}
