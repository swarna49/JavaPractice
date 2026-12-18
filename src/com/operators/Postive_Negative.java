package com.operators;

import java.util.Scanner;

public class Postive_Negative {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	   Scanner sc=new Scanner(System.in);
	   int a=sc.nextInt();
       String b=(a<0)?"negative":"postive";
       System.out.println(b);
	}

}
