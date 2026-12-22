/*Question 5: Largest of Three Numbers.

Write a Java program using if-else-if statements.

Take three numbers as input and print the largest number.*/

package languageStatements1;

import java.util.Scanner;

public class GreaterNot {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		int c=sc.nextInt();
		if(a>=b && a>=c) {
			System.out.println("a is big");
		}else if(b>=a && b>=c) {
			System.out.println("b is big");
		}else {
			System.out.println("c is big");
		}

	}

}
