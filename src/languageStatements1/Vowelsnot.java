/*Check whether a character is a vowel or consonant.*/

package languageStatements1;

import java.util.Scanner;

public class Vowelsnot {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      Scanner sc=new Scanner(System.in);
      char a=sc.next().charAt(0);
      if(a=='a'||a=='e'||a=='i'||a=='o'||a=='u') {
    	  System.out.println("voewls");
      }
      else {
    	  System.out.println("not vowels");
      }
	}
}
