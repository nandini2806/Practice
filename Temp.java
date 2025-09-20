package com.codes;

import java.util.Scanner;

public class Temp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter temperature");
		float t=sc.nextFloat();
		float f=(t*9/5)+32f;
		System.out.println("Converson of degree celcius to fahrenhat:" +f);

	}

}
