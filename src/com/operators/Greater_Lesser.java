/*Declare "a = 25, b = 15, c = 10". Using relational and logical operators, 
 check whether "a > b" and "b > c". Display the boolean result*/
package com.operators;

import java.util.Scanner;

public class Greater_Lesser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		int c=sc.nextInt();
		boolean result = (a > b) && (b > c) ? true : false;

        System.out.println(result);			
	}

}
