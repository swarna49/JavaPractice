/*/*Take a person's age as input. Print if they are eligible to vote (18+).
 *  If they are 60 or older, also print that they qualify for senior citizen benefits.*/

package languageStatements1;

import java.util.Scanner;

public class Vote {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc=new Scanner(System.in);
	        System.out.println("enter your age");
	        int age=sc.nextInt();
	        if(age>=60) {
	        	System.out.println("your are eligible");
	        	System.out.println("they qualify for senior citizen benefits");
	        }else if (age>18){
	        	System.out.println("you are eligible");
	        }else if(age>=0&&age<=18){
	        	System.out.println("your are not eligible");
	        }else {
	        	System.out.println("invalid");
	        }
	}

}
