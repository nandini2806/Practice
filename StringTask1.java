package com.codes;

public class StringTask1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String st1="jbk";
		String st2="pune";
		String st3="kiran";
		st1=st2;//the value of st2 is store in st1 that is pune
		st3=st1;//the value of st1 is store in st3 that is again pune
		System.out.println(st1);//pune
		System.out.println(st2);//pune
		System.out.println(st3);//pune
		
		System.out.println(st1==st2);
		System.out.println(st1==st3);
		System.out.println(st2==st3);
	}

}
