/*Next Question 6: Age Category
Write a Java program using else-if:
- 0–12 → Child
- 13–19 → Teenager
- 20–35 → Young Adult
- 36–59 → Adult
- 60 and above → Senior Citizen
- Negative age → Invalid age*/


package languageStatements1;

import java.util.Scanner;

public class AgeDetail {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         Scanner sc=new Scanner(System.in);
         int age=sc.nextInt();
         if(age>60) {
        	 System.out.println("senior citizen");
         }else if(age>=0 && age<=12) {
        	 System.out.println("child");
         }else if(age>=13 && age<=19) {
        	 System.out.println("teeeneger");
         }else if(age>=20 && age<=35) {
        	 System.out.println("young adult");
         }else if(age>=36 && age<=59) {
        	 System.out.println("adult");
         }else {
        	 System.out.println("invalid age");
         }
	}

}
