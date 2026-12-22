/*Check Vowel or Consonant

Write a program to check whether an entered alphabet is:
- Vowel
- Consonant
- Not an alphabet*/


package languageStatements1;

import java.util.Scanner;

public class Vowels {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       Scanner sc=new Scanner(System.in);
       char ch=sc.next().charAt(0);
       if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
    	   System.out.println("vowels");
       }else if(ch!='a'||ch!='e'||ch!='i'||ch!='o'||ch!='u') {
    	   System.out.println("consonats");
       }else {
    	   System.out.println("not an alphabet");
       }
	}

}
