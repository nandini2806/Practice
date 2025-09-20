package com.codes;

import java.util.Scanner;

public class CalculatePercentage {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter marks of Physics");
		int phy=sc.nextInt();
		System.out.println("Enter marks of Chemistry");
		int chem=sc.nextInt();
		System.out.println("Enter marks of Maths");
		int math=sc.nextInt();
		System.out.println("Enter marks of IT");
		int it=sc.nextInt();
		System.out.println("Enter marks of Biology");
		int bio=sc.nextInt();
		
		int total=phy+chem+math+it+bio;
		int avg=total/5;
		int per=total*100/500;
		
		System.out.println("Percentag is "+per+" %");
		


	}

}
