package com.AnshujGupta;

public class CalculatorWithOOPs{
	public static void main(String args[]) {
		
		int a = 5;
		int b = 4;
		
		CalculaterImpl obj1 = new CalculaterImpl();
		System.out.println("Addition is " + obj1.add(a,b));
		System.out.println("Subtraction is " + obj1.sub(a,b));
	}
}

class CalculaterImpl{
	
	public int add(int n1, int n2) {
		return (n1 + n2);
	}
	
	public int sub(int n1, int n2) {
		return (n1 - n2);
	}
}