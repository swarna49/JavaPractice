/*Check if a given year is a leap year using nested conditions:• 
 * Divisible by 4 -> Check if divisible by 100 -> If yes, must also be divisible by 400.
 */

package SwitchProblems;

import java.util.Scanner;

public class Leap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a leap year");
		int year = sc.nextInt();
		if (year % 400 == 0) {
			System.out.println("ITS LEAP YEAR" + " " + year);
		} else if (year % 100 == 0) {
			System.out.println("noit");

		} else if (year % 4 == 0) {
			System.out.println("ITS   LEAP YEAR" + " " + year);
		} else {
			System.out.println("ITS not  LEAP YEAR" + " " + year);
		}

	}

}
