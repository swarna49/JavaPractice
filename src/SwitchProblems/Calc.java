package SwitchProblems;

import java.util.Scanner;

public class Calc {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int a=sc.nextInt();
		System.out.println("Enter b number");
		int b =sc.nextInt();
		System.out.println("ENTER ANY SYMBOL + - * / %");
		String sym=sc.next();
		switch(sym) 
		{
		case "+" ->
		{
			System.out.println("THE ADDITION OF TWO NUMBER IS"+" "+ (a+b));
		}
		case "-" ->{
			System.out.println("THE DIFFERENCE OF TWO NUMBER IS"+" "+ (a-b));
		}
		case "*" ->{
			System.out.println("THE MULTIPLICATION OF TWO NUMBER IS"+" "+ (a*b));
		}
		case "/" ->{
			System.out.println("THE DIVISION OF TWO NUMBER IS"+" "+ (a/b));
		}
		case "%" ->{
			System.out.println("THE REMAINDER OF TWO NUMBER IS"+" "+ (a%b));
		}
		default -> System.out.println("invalid");
		
	}

}

}
