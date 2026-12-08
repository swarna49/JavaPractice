//Question 3: Student Details – Default Constructor
//Create a Student class with the following variables:
//- Student ID
//- Student Name
//- Marks
//- Grade
//Requirements:
//1. Declare all four instance variables.
//2. Do not write any constructor in the class.
//3. Create 3 objects in the main method.
//4. Create a display() method.
//5. Display all three objects' details.


// ans Manam constructor rayakunda object create chesinappudu 
//Java compiler automatically default constructor provide chesthundi.
// technical explanation of a default constructor.
//A default constructor is a constructor provided automatically by the Java compiler 
//when no constructor is explicitly declared in a class. It initializes instance variables with their default values.
package constructorsproblems;

public class StudentDefault {
    int EmployeeId;
    String name;
    double sal;
    void display() {
    	System.out.println("the employee id is"+" : "+EmployeeId);
    	System.out.println("the employee name is"+" : "+name);
    	System.out.println("the employee sal is"+" : "+sal);
        System.out.println("****************************************");
    	
    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StudentDefault s1=new StudentDefault();
		s1.display();
		StudentDefault s2=new StudentDefault();
		s2.display();
		StudentDefault s3=new StudentDefault();
		s3.display();
		
	}

}
