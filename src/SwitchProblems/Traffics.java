package SwitchProblems;

import java.util.Scanner;

public class Traffics {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter any color");
		String a=sc.nextLine();
		String s1;
		do {
			System.out.println("Enter any color (red/yellow/green):");
            s1 = sc.next();
		switch(s1) {
		case "red" -> System.out.println("READY TO MOVE");
		case "yellow" -> System.out.println("STEADY TO SLOW");
		case "green" -> System.out.println("READY TO GO");
		   case "exit" ->
           System.out.println("EXITING");
		default -> System.out.println("INVALID");
		}
	}while(!a.equalsIgnoreCase("exit"));
}

}
