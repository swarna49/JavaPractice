package com.operators;

import java.util.Scanner;

public class Swapping3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a value");
		int a =sc.nextInt();
		System.out.println("enter b value");
		int b=sc.nextInt();
        a=b+a;
        b=a-b;
        a=a-b;
        System.out.println("enter a value "+a);
        System.out.println("enter b value "+b);
	}

}
