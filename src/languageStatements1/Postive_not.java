/*Check Positive, Negative or Zero

Write a program to check whether a number is positive, negative or zero.*/

package languageStatements1;

import java.util.Scanner;

public class Postive_not {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Scanner sc=new Scanner(System.in);
        System.out.println("enter your number");
        int n=sc.nextInt();
        if(n>0) {
        	System.out.println("positive number");
        }else if(n<0) {
        	System.out.println("negitive number");
        }else {
        	System.out.println("the number is 0");
        }
        
	}

}
