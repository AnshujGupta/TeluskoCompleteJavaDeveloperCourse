package com.AnshujGupta;

public class StringPractice {
	public static void main(String args[]) {

		String name = "Anshuj";
		String name1 = "Anshuj";
		System.out.println(name.hashCode());
		System.out.println(name1.hashCode());
		System.out.println(name);
		System.out.println("Hello " + name);
		
		name = name + name;
		System.out.println(name.hashCode());
		
	}
}
