/*2. Store a hardcoded string "Java123". 
 * Take a string input and print "Access Granted" if both strings match.
*/


package languageStatements1;

import java.util.Scanner;

public class Match {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      Scanner sc=new Scanner(System.in);
      String s="Java123";
      String s1= sc.nextLine();
      if(s.equals(s1)) {
    	  System.out.println("both are equal");
      }
      else {
    	  System.out.println("both are not  equal");  
      }
	}

}
