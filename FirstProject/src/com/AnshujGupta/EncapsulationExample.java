package com.AnshujGupta;

class Human {
	private int age;
	private String name;

	public int getAge() {
		return age;
	}

	public void setAge(int a) {
		age = a;
	}

	public String getName() {
		return name;
	}

	public void setName(String n) {
		name = n;
	}
}

public class EncapsulationExample {
	public static void main(String a[]) {
		Human obj = new Human();
		obj.setAge(30);
		obj.setName("Anshuj");
		System.out.println(obj.getAge() + " and " + obj.getName());
	}
}
