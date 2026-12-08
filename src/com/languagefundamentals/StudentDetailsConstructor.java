package com.languagefundamentals;

public class StudentDetailsConstructor {
//Create a Student class with student ID, name and marks. 
//Use a constructor to initialize and display student details
	int studentID;
	String name;
	int marks;
	//no-arg
	StudentDetailsConstructor(){
		studentID=101;
		name="swarna";
		marks=10;
	}
	StudentDetailsConstructor(int studentID,String name,int marks){
		this.studentID = studentID;
	    this.name = name;
	    this.marks = marks;
	}
	void display() {
        System.out.println(studentID);
        System.out.println(name);
        System.out.println(marks);
        System.out.println("******************************************");
    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StudentDetailsConstructor s1=new StudentDetailsConstructor();
		StudentDetailsConstructor s2=new StudentDetailsConstructor(102,"pavan",80);
		s2.display();
        s1.display();
	}

}
