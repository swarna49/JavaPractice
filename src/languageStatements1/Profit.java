/*Profit or Loss Calculator.

Write a Java program using if-else-if statements.

Take Cost Price (CP) and Selling Price (SP) as input.

Conditions:
- SP > CP → Profit
- CP > SP → Loss
- SP == CP → No Profit No Loss*/

package languageStatements1;

import java.util.Scanner;

public class Profit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int sp=sc.nextInt();
		int cp=sc.nextInt();
		int profit;
		int loss;
		if(sp==cp) {
			System.out.println("no profit no loss");
		}else if(sp>cp) {
			profit=sp-cp;
			System.out.println(" profit"+profit);
		}else {
			loss=cp-sp;
			System.out.println(" loss"+loss);
		}

	}

}
