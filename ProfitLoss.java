package com.codes;

import java.util.Scanner;

public class ProfitLoss {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Cost Price");
		int cPrice=sc.nextInt();
		System.out.println("Enter Selling Price");
		int sPrice=sc.nextInt();
		
		if(cPrice>sPrice) {
			int loss=cPrice-sPrice;
			System.out.println("Loss is "+loss);
		}else {
			int profit=sPrice-cPrice;
			System.out.println("Profit is "+profit);
		}

	}

}
