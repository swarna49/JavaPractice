package com.languagefundamentals;

public class demo1 {
	
	static int accountCount = 12340;
	int account_number;
	String Holder_name;
	long mobilenumber;
	int IFSC_code;
	int balence;
	void user(){
		demo1 s=new demo1();
		
		s.account_number= accountCount++;
		
		s.Holder_name="swarna";
		s.mobilenumber=9110352467l;
		s.IFSC_code=1234;
		s.balence=890;
		demo1 s1=new demo1();
		s1.account_number= accountCount++;
		s1.Holder_name="swa";
		s1.mobilenumber=9110352469l;
		s1.IFSC_code=1236;
		s1.balence=1000;	
		System.out.println("Account Number: " + s.account_number);
        System.out.println("Holder Name: " + s.Holder_name);
        System.out.println("Mobile Number: " + s.mobilenumber);
        System.out.println("IFSC Code: " + s.IFSC_code);
        System.out.println("Balance: " + s.balence);

        System.out.println("------------------------");

        System.out.println("Account Number: " + s1.account_number);
        System.out.println("Holder Name: " + s1.Holder_name);
        System.out.println("Mobile Number: " + s1.mobilenumber);
        System.out.println("IFSC Code: " + s1.IFSC_code);
        System.out.println("Balance: " + s1.balence);

        System.out.println("------------------------");
        System.out.println("Next Account Count: " + accountCount);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		demo1 s3=new demo1();
		s3.user();
		
	  
	  

	}

}
