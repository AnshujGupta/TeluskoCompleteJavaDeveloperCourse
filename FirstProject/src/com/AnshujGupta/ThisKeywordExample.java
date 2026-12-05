package com.AnshujGupta;

class Human1 {
	private int age;
	private String name;

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
}

public class ThisKeywordExample {
	public static void main(String a[]) {
		Human1 obj = new Human1();
		obj.setAge(30);
		obj.setName("Anshuj");

		System.out.println(obj.getAge() + " , " + obj.getName());
	}
}
