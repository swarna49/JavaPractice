/*3. Evaluate the following expression and display the final values. Reassign new values and repeat.

I/P:

int a = 10, b = 5, c = 3;

int d = a++ + ++b * c-- - --a + b++ * ++c - a-- + --b * c++;*/
package com.operators;

public class Pre_Post {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        int a=10;
        int b=5;
        int c=3;
        int d=a++ + ++b * c-- - --a + b++ * ++c - a-- + --b * c++;
        System.out.println(d);
	}

}
