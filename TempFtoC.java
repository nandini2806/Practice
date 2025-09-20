package com.codes;

import java.util.Scanner;

public class TempFtoC {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter temperature");
		float t=sc.nextFloat();
		float fTemp=(t-32)/1.8f;
		System.out.println(fTemp);
		

	}

}
