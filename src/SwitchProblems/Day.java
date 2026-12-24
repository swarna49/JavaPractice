package SwitchProblems;

import java.util.Scanner;

public class Day {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       Scanner sc=new Scanner(System.in);
       System.out.println("enter a number");
       int number=sc.nextInt();
       switch(number) {
       case 1 -> System.out.println("monday"); 
       case 2 -> System.out.println("Tuesday"); 
       case 3 -> System.out.println("Wednesday"); 
       case 4 -> System.out.println("Friday"); 
       case 5 -> System.out.println("Satursday"); 
       case 6 -> System.out.println("sunday"); 
       default -> System.out.println("invalid");
       
       }
	}

}
