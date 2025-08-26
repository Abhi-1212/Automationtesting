package com.artoftesting.test;

public class Practice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		car();
	}
	public static void car  () {
		try {
			int a=5;
			int b=5/0;
			System.out.println(b);
			
		} catch (ArithmeticException e) {
			// TODO: handle exception
		
		System.out.println(e.getMessage());
			
		}
		
		
		
		
	}
}
