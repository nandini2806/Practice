package com.codes;

import java.util.Scanner;

public class LargestBetweenThreeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 1st number");
		int first=sc.nextInt();
		System.out.println("Enter 2nd number");
		int sec=sc.nextInt();
		System.out.println("Enter 3rd number");
		int third=sc.nextInt();
		
		if(first>sec&&first>third) {
			System.out.println(first+" First is largest");
		}else if(sec>first&&sec>third) {
			System.out.println(sec+" Second is largest");
		}else if(third>first&&third>sec) {
			System.out.println(third+" Third is largest");
		}


	}

}
