package com.codes;

import java.util.Scanner;

public class AreaOfCircle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Radius Of Circle");
		float radius=sc.nextFloat();
		
		float area=3.14f*radius*radius;
		
		System.out.println("Area Of Circle is "+area);

	}

}
