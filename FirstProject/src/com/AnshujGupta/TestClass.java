package com.AnshujGupta;

public class TestClass {
	public static void main(String args[]) {

//		CalculatorImpl obj = new CalculatorImpl();
//		System.out.println(obj.sampleMethod());
//		System.out.println(obj.a);
		for (int i = 0; i < 10; i++) {
			System.out.println(Math.random());

		}
	}
}

class CalculatorImpl {
	public int a = 10;

	public int sampleMethod() {
		// int a = 10;
		return a;
	}
}