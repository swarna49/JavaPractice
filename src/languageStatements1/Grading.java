/*2. Student Grading System: Take marks (0–100) as input and assign a grade:
        • 90–100: Grade A
        • 80–89: Grade B
        • 70–79: Grade C
        • 60–69: Grade D
        • Below 60: Fail
        • Also handle invalid input
          (less than 0 or greater than 100).*/


package languageStatements1;

import java.util.Scanner;

public class Grading {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter your marks");
		int marks=sc.nextInt();
		if(marks < 0 || marks > 100) {
            System.out.println("Invalid marks");
        }
		else if(marks>=90 && marks <=100) {
			System.out.println("Grade A");
		}
		else if(marks>=80 && marks <=89) {
			System.out.println("Grade B");
		}
		else if(marks>=70 && marks <=79) {
			System.out.println("Grade C");
		}
		else if(marks>=60 && marks <=69) {
			System.out.println("Grade D");
		}
		else  {
			System.out.println("fail");
		}
		


	}

}
