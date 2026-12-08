package com.languagefundamentals;

public class Literal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       int pricemobile=15000;
       long bankbal=5000000000L;
       float gst=(pricemobile*18.5f)/100;
       System.out.println("the gst is"+" : "+gst);
       
       double discount=12.5;
       double gstd=(pricemobile*discount)/100;
       System.out.println("the gstd is"+" : "+gstd);
       double finalprice=pricemobile-discount;
       double finalpricec=finalprice+gst;
       System.out.println("enter finalpricec"+" : "+finalpricec);
       // all literal values
       System.out.println("enter price mobile"+" : " +pricemobile);
       System.out.println("enter bankbalence"+" : "+bankbal);
       System.out.println("enter discount"+" : "+discount);
       System.out.println("enter finalpricec"+" : "+finalpricec);
	}
}
