package com.operators;

public class Average_Method {
	void Student() {
		int math=91;
		int science=23;
		int f=89;
		totals(math,science,f);
	}
    void totals(int math,int science,int f) {
           int t1=math+science+f;
           System.out.println(t1);
           doublea(t1);
    	
    }
    void doublea(int total) {
    	double d1=total/3.0;
    	
    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Average_Method a1=new Average_Method();
		a1.Student();
		
	}

}
