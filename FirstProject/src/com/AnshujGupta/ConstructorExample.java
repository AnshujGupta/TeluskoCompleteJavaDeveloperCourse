package com.AnshujGupta;

public class ConstructorExample {
	public static void main(String a[]) {
		Human2 obj = new Human2();
		Human2 obj1 = new Human2();

		System.out.println(obj.getName() + " : " + obj.getAge());
	}
}

class Human2 {
	private String name;
	private int age;

	public Human2() {
		System.out.println("Construtor invoked");
		name = "Anshuj";
		age = 29;
	}

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

}
