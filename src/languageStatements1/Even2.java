/*Given an integer, print "Even" if it is divisible by 2 else print "odd"*/

package languageStatements1;

import java.util.Scanner;

public class Even2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		if(a%2==0) {
			System.out.println("even");
		}else {
			System.out.println("false");
		}
			

	}

}
