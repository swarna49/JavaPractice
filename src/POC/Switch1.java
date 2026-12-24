/*Take an integer (1 to 7) and print the corresponding day name (e.g., 1 -> Monday). 
 * Handle invalid numbers in the default block
 */

package POC;

import java.util.Scanner;

public class Switch1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);

		   String yn;
		
		// TODO Auto-generated method stub
	   do {
		   System.out.println("Enter a number");

		   int num=sc.nextInt();
			
		   switch(num){
		   case 1->System.out.println("DISPLAY AS MONDAY");
		   case 2->System.out.println("DISPLAY AS TUESDAY");
		   case 3->System.out.println("DISPLAY AS WEDNESDAY");
		   case 4->System.out.println("DISPLAY AS THURSDAY");
		   case 5->System.out.println("DISPLAY AS FRIDAY");
		   case 6->System.out.println("DISPLAY AS SATURSDAY");
		   case 7->System.out.println("DISPLAY AS SUNDAY");
		   default ->System.out.println("THIS IS INVALID");
		  
		}
		   System.out.println("DO YOU WANT TO CONTINUE YES OR NO");
		    yn=sc.next();
	   }while(yn.equalsIgnoreCase("yes"));

	}

}
