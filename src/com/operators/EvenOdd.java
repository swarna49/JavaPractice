package com.operators;

import java.util.Scanner;

public class EvenOdd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       Scanner sc=new Scanner(System.in);
       int a=sc.nextInt();
       String b=(a&1)==0?"even":"odd";
       System.out.println(b);
	}

}
