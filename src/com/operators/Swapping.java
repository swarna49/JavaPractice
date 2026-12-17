package com.operators;

import java.util.Scanner;

public class Swapping {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a value");
		int a =sc.nextInt();
		System.out.println("enter b value");
		int b=sc.nextInt();
		int c=a;
	    a=b;
	    b=c;
		System.out.println("the a value is "+a);
		System.out.println("the b value is" +b);
		
		
	}

}
