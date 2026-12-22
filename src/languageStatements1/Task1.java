/*Take an integer input and print "Positive" 
 * if the number is greater than zero. if the number is less than zero print "negative".*/

package languageStatements1;

import java.util.Scanner;

public class Task1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number");
        int a= sc.nextInt();
        if(a>=0) {
        	System.out.println("the number is postive");
        }
        else {
        	System.out.println("the number is negitive");
        }
        
        
	}

}
