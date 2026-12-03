package com.languagefundamentals;

import java.util.Scanner;

public class Studentdetails {

	    void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a name");
    	
		String name=sc.nextLine();
		System.out.println("enter your total marks");
		int total=sc.nextInt();
		System.out.println("enter a rollnumber");
		long rollnum=sc.nextLong();
		
		studentdetails1(name,total,rollnum);
		
		System.out.println("enter your marks");
		int marks=sc.nextInt();
		setmarks(marks);
		sc.close();
		// TODO Auto-generated method stub
        
	}
    void studentdetails1(String name,int total,long rollnum) {
    	System.out.println("enter a name"+" "+ name);
    	System.out.println("enter your total marks"+" "+total);
    	System.out.println("enter a rollnumber"+" "+rollnum);  	
    }
    static void setmarks(int marks) {
    	System.out.println("enter your marks"+" "+ marks);
    	grade(marks);
    }
    static void grade(int marks) {
    	if(marks>90) {
    		System.out.println("A");
    	}if(marks>75 && marks<90) {
    		System.out.println("B");
    	}else if(marks>50 && marks<74) {
    		System.out.println("C");
    	}else {
    		System.out.println("fail");
    	}
    }
}
