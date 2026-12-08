package com.languagefundamentals;

public class StudentConstructor {
//Write a Java program to create a class Student with a no-argument constructor
// to initialize and display student details.
	int id;
	String name;
	double sal;
	StudentConstructor(){
		id=101;
		name="swarna";
		sal=10000.0;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		StudentConstructor s1=new StudentConstructor();
		 System.out.println(s1.id);
	     System.out.println(s1.name);
	     System.out.println(s1.sal);
		
	}

}
