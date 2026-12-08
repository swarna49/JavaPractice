//Question 2: Employee Details
//Create an Employee class with the following variables:
//- Employee ID
//- Employee Name
//- Salary
//Requirements:
//1. Create a constructor to initialize employee details.
//2. Create a display method to print employee details.
//3. Create 3 objects with different employee details.
//4. Display all three employees' details.



package constructorsproblems;

public class EmployeeDetails {
    int EmployeeId;
    String name;
    int sal;
    EmployeeDetails(){
    	EmployeeId=1;
    	name="pavanswarna";
    	sal=800000;
    }
    EmployeeDetails(int m,String s1,int amount){
    	EmployeeId=m;
    	name=s1;
    	sal=amount;
    	
    }
    // when two parameterized declare the jvm will think where to go 
    // so first we written both with same parameter and same order so duplication occurs
    // so order marachali or one parameter should less
    EmployeeDetails(int sal,int EmployeeId,String name){
    	this.sal=sal;
    	this.EmployeeId=EmployeeId;
    	this.name=name;
    	
    }
    void display() {
    	System.out.println("the employee id is"+" : "+EmployeeId);
    	System.out.println("the employee name is"+" : "+name);
    	System.out.println("the employee sal is"+" : "+sal);
        System.out.println("****************************************");
    	
    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EmployeeDetails d1=new EmployeeDetails();
		d1.display();
		EmployeeDetails d2=new EmployeeDetails(2,"sai",90000);
		d2.display();
		
		EmployeeDetails d3=new EmployeeDetails(3,"sofia",70000);
		d3.display();
		

	}

}
