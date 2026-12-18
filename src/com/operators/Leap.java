package com.operators;

import java.util.Scanner;

public class Leap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		String result = (a % 400 == 0 || (a % 4 == 0 && a % 100 != 0))
                ? "Leap Year" : "Not Leap Year";
		System.out.println(result);
	}

}
