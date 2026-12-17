package com.operators;

import java.util.Scanner;

public class Even_Odd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		if((a&1)==0) {
			System.out.println("even");		
			}
		else {
			System.out.println("odd");
		}
		

	}

}
