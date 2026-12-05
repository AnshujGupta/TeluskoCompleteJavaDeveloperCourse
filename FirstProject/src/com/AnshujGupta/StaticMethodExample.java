package com.AnshujGupta;

public class StaticMethodExample {
	public static void main(String args[]) {

		Mobile obj1 = new Mobile();
		obj1.name = "Samsung";
		obj1.price = 500;
		Mobile.os = "Android";

		Mobile obj2 = new Mobile();
		obj2.name = "Xiaomi";
		obj2.price = 1000;

		obj1.show();
		obj2.show();
		Mobile.staticShow(obj1);
	}
}

class Mobile {

	String name;
	int price;
	static String os;

	void show() {
		System.out.println("NONSTATIC" + " " + name + " " + price + " " + os);
	}

	static void staticShow(Mobile obj) {
		System.out.println("STATIC" + " " + obj.name + " " + obj.price + " " + os);
	}
}
