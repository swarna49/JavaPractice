/*Electricity Bill Calculator

Calculate the electricity bill based on units.
Units	Rate per unit
0–100	₹2
101–200	₹3
201–300	₹5
Above 300	₹7
For now, calculate the entire bill using the applicable rate.*/



package languageStatements1;

import java.util.Scanner;

public class Bill {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       Scanner sc=new Scanner(System.in);
       System.out.println("enter units");
       int units=sc.nextInt();
       int rate;
       if(units>300) {
    	   rate=units*7;
    	   System.out.println("enter rate"+rate);
    	   
       }else if(units>=0 && units<=100) {
    	   rate=units*2;
    	   System.out.println("enter rate"+rate);
    	   
       }else if(units>=101 && units<=200) {
    	   rate=units*3;
    	   System.out.println("enter rate"+rate);
    	   
       }else if(units>=201 && units<=300) {
    	   rate=units*5;
    	   System.out.println("enter rate"+rate);
    	   
       }else {
    	   System.out.println("not found");
       }
       
	}

}
