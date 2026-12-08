package com.languagefundamentals;

import java.util.Scanner;

public class ArthimeticConstructor {
//1. Write a Java Program take 4 methods with two arguments and every method do different arithmetic calculation , 
//Each method Result should be passed into first argument to its next method continue the process for all methods 
	
ArthimeticConstructor(){
	System.out.println("the constructor called");
	}
int  add(int a,int b) {
	return a+b;
}
int sub(int a,int b) {
	return a-b;
}
int div(int a,int b) {
	return a/b;
}
int mul(int a,int b) {
	return a*b;
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArthimeticConstructor a1=new ArthimeticConstructor();
		Scanner sc=new Scanner(System.in);
		System.out.println("enter two numbers");
		int a=sc.nextInt();
		int b=sc.nextInt();
		int b2=a1.add(a,b);
		System.out.println("the addition is"+" : "+b2);
		int b3=a1.sub(b2, b);
		System.out.println("the sub is"+" : "+b3);
		int b4=a1.div(b3,b);
		System.out.println("the div is"+" : "+b4);
		int b5=a1.mul(b4, b);
		System.out.println("the mul is"+" : "+b5);
		
	}
}
