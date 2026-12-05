package com.AnshujGupta;

public class StaticVariableExample {

	public static void main(String args[]) {

		Moblie1 obj1 = new Moblie1();
		obj1.name = "Apple";
		
		Moblie1.price = 30000;

		Moblie1 obj2 = new Moblie1();
		obj2.name = "Samsung";

		obj1.show();
		obj2.show();
	}

}

class Moblie1 {

	String name;
	static int price;

	void show() {
		System.out.println(name + ": Rs." + price);
	}
}