package SwitchProblems;

import java.util.Scanner;

public class Month {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
	    System.out.println("enter a number");
	    int number=sc.nextInt();
	    switch(number) {
	    case 1 ->System.out.println("JAN");
	    case 2 ->System.out.println("FEB");
	    case 3 ->System.out.println("MARCH");
	    case 4 ->System.out.println("APRIL");
	    case 5 ->System.out.println("MAY");
	    case 6 ->System.out.println("JUNE");
	    case 7 ->System.out.println("JULY");
	    case 8 ->System.out.println("AUG");
	    case 9 ->System.out.println("SEPT");
	    case 10 ->System.out.println("OCT");
	    case 11->System.out.println("NOV");
	    case 12->System.out.println("DEC");
	    default -> System.out.println("invalid");
	    }

	}

}
