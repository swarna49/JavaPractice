package com.operators;

public class SmallestThree {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a = 45;
        int b = 20;
        int c = 10;

        int smallest = (a < b) ?
                ((a < c) ? a : c) :
                ((b < c) ? b : c);

        System.out.println(smallest + " is smallest");

	}

}
