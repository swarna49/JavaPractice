/*Write a Java program to calculate the total and average marks of a student in three subjects using arithmetic operators.*/
package com.operators;

import java.util.Scanner;

public class Average {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter math marks");
		int maths=sc.nextInt();
		System.out.println("enter science marks");
		int science=sc.nextInt();
		System.out.println("enter f marks");
		int f=sc.nextInt();
		int total=maths+science+f;
		System.out.println("total marks"+total);
		double average=total/3.0;
		System.out.println("average marks are"+average);
		}

}
