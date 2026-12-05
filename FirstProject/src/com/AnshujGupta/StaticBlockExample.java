package com.AnshujGupta;

public class StaticBlockExample {
	public static void main(String args[]) {

		Mobile2 obj1 = new Mobile2();
		// obj1.name = "Samsung";
		// obj1.price = 500;
		// Mobile2.os = "Android";

		Mobile2 obj2 = new Mobile2();
		// obj2.name = "Xiaomi";
		// obj2.price = 1000;

		obj1.show();
		obj2.show();
		Mobile2.staticShow(obj1);
		Mobile2.staticShow(obj2);
	}
}

class Mobile2 {

	static String os;

	static {
		System.out.println("in STATIC block");
		os = "ios";
	}

	String name;
	int price;

	Mobile2() {

		System.out.println("in CONSTRUCTOR");
		name = "name";
		price = 100;
	}

	void show() {
		System.out.println("NONSTATIC" + " " + name + " " + price + " " + os);
	}

	static void staticShow(Mobile2 obj) {
		System.out.println("STATIC" + " " + obj.name + " " + obj.price + " " + os);
	}
}
