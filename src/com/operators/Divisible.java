package com.operators;

import java.util.Scanner;

public class Divisible {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		   int a=sc.nextInt();
		   String b=(a%5==0)?"divisible by 5":"not divisible";
		   System.out.println(b);
	}

}
