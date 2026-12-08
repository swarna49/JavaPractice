package constructorsproblems;

import com.languagefundamentals.StudentDetailsConstructor;

public class Studentdetails {

	int studentID;
	String name;
	int marks;
	//no-arg
	Studentdetails(){
		studentID=101;
		name="swarna";
		marks=10;
	}
	Studentdetails(int studentID,String name,int marks){
		this.studentID = studentID;
	    this.name = name;
	    this.marks = marks;
	}
	void display() {
        System.out.println(studentID);
        System.out.println(name);
        System.out.println(marks);
        System.out.println("******************************************");
    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Studentdetails s1=new Studentdetails();
		Studentdetails s2=new Studentdetails(102,"pavan",80);
		s2.display();
        s1.display();
	}


}
