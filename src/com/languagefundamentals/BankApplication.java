package com.languagefundamentals;

import java.util.Scanner;

public class BankApplication {

        void main(String[] args) {
        	welcomeMessage();
        	Scanner sc=new Scanner(System.in);
        	System.out.println("enter your name");
        	String name=sc.nextLine();
        	System.out.println("enter your mobilenum");
        	long mobileNumber=sc.nextLong();
        	setCustomerDetails(name,mobileNumber);
        	sc.nextLine();
        	System.out.println("enter your bank name");
        	String bname=sc.nextLine();
        	getbankname(bname);
        	System.out.println("enter your amount");
        	double amount=sc.nextDouble();
        	System.out.println("enter your rate");
        	double rate=sc.nextDouble();
        	System.out.println("enter your years");
        	int years=sc.nextInt();
        	
        	calculateInterest(amount,rate,years);
        	
        	
        	
		
	}
    void welcomeMessage() {
    	System.out.println("Welcome to our bank");
        }
    void setCustomerDetails(String name, long mobileNumber) {
    	System.out.println("enter your name"+" "+ name);
    	System.out.println("enter your mobilenum"+" "+ mobileNumber);
    }
    void getbankname(String bname) {
    	System.out.println("enter your bank name"+" "+ bname);
    }
    static void calculateInterest(double amount, double rate, int years) {
    	System.out.println("enter your amount"+" "+ amount);
    	System.out.println("enter your rate"+" "+ rate);
    	System.out.println("enter your years"+" "+ years);
    	si(amount ,rate,years);
    }
    static void si(double amount,double rate,int years) {
    	 double si=amount*rate*years/100;
    	 System.out.println("final si amount is"+" "+ si);
    }
}
