package constructorsproblems;

public class ConstructorChainingE {
    int empid;
    String name;
    String dept;
    int sal;
    ConstructorChainingE(){
    	this(201);
    	System.out.println("no-arg constructor called");
    }
    ConstructorChainingE(int empid){
    	this(empid,"Rahul");
    	System.out.println("1 arg constructor called");
    }
    ConstructorChainingE(int empid,String name){
    	this(empid,name,"java");
    	System.out.println("2 arg constructor called");
    }
    ConstructorChainingE(int empid,String name,String dept){
    	this(empid,name,dept,25000);
    	System.out.println("3 arg constructor called");
    }
    ConstructorChainingE(int empid,String name,String dept,int sal){
    	this.empid=empid;
    	this.name=name;
    	this.dept=dept;
    	this.sal=sal;
    	System.out.println("4 arg constructor called");
    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ConstructorChainingE e1 =
	            new ConstructorChainingE(201, "Suresh");

	    System.out.println();

	    ConstructorChainingE e2 =
	            new ConstructorChainingE(202);

	    System.out.println();

	    ConstructorChainingE e3 =
	            new ConstructorChainingE();

	    System.out.println();

	    System.out.println("----- Employee 1 -----");
	    System.out.println(e1.empid);
	    System.out.println(e1.name);
	    System.out.println(e1.dept);
	    System.out.println(e1.sal);

	    System.out.println("----- Employee 2 -----");
	    System.out.println(e2.empid);
	    System.out.println(e2.name);
	    System.out.println(e2.dept);
	    System.out.println(e2.sal);

	    System.out.println("----- Employee 3 -----");
	    System.out.println(e3.empid);
	    System.out.println(e3.name);
	    System.out.println(e3.dept);
	    System.out.println(e3.sal);
	}

}
