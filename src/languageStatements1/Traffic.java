/*Traffic Signal
Write a Java program using if-else-if statements.

Take a traffic signal color as input.

Conditions:
- Red → Stop
- Yellow → Get Ready
- Green → Go
- Any other color → Invalid Signal*/


package languageStatements1;

import java.util.Scanner;

public class Traffic {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String color=sc.next();
		if (color.equalsIgnoreCase("red")) {
            System.out.println("Stop");
        }
        else if (color.equalsIgnoreCase("yellow")) {
            System.out.println("Get Ready");
        }
        else if (color.equalsIgnoreCase("green")) {
            System.out.println("Go");
        }
        else {
            System.out.println("Invalid Signal");
        }
	}

}
