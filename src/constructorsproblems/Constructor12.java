/*Create a Car class with brand, model, and year. Create a 2-parameter
 *  constructor (brand, model) 
 *  that calls a 3-parameter constructor (brand, model, 2026)
 *   using the this() keyword.
 */


package constructorsproblems;

public class Constructor12 {
	String brand;
	String model ;
    int year;
    Constructor12(){
    	this("Honda");
    }
    Constructor12(String brand){
    	
    	System.out.println("enter 1 arg constructor");
    	this(brand,"suziki");
    }
    Constructor12(String brand,String model){
    	System.out.println("2-arg constructor called");
    	this(brand,model,2026);
    	
    }
    Constructor12(String brand,String model,int year){
    	this.brand=brand;
    	this.model=model;
    	this.year=year;
    	System.out.println("enter car details");
    	System.out.println("enter brand of the car"+" : "+brand);
    	System.out.println("enter model of the car"+" : "+model);
    	System.out.println("enter year of the car"+" : "+year);
    	System.out.println("****************************************");
    	
    }
    void info() {
    	System.out.println("enter car details");
    	System.out.println("enter brand of the car"+" : "+brand);
    	System.out.println("enter model of the car"+" : "+model);
    	System.out.println("enter year of the car"+" : "+year);
    	System.out.println("****************************************");
    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Constructor12 c1=new  Constructor12();
		 Constructor12 c2=new Constructor12("activa");
		 
		 
	}

}
