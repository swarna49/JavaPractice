package com.operators;

import java.util.Scanner;

public class Biggest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		   int a=sc.nextInt();
		   int b=sc.nextInt();
		   int c=(a>b)?a:b;
		   System.out.println("the biggest is"+c);
	}

}
