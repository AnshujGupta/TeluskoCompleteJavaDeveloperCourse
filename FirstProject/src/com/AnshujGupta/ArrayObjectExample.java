package com.AnshujGupta;

public class ArrayObjectExample {

	public static void main(String args[]) {
		
		Student s1 = new Student();
		s1.rollNo = 2;
		s1.marks = 70;
		s1.name = "Amit";
		
		Student s2 = new Student();
		s2.rollNo = 3;
		s2.marks = 80;
		s2.name = "Anshuj";
		
		Student s3 = new Student();
		s3.rollNo = 4;
		s3.marks = 12;
		s3.name = "Sanchit";
		
		Student arrayName[] = new Student[4];
		arrayName[0] = s1;
		arrayName[1] = s2;
		arrayName[2] = s3;
		
		for(int i=0; i<arrayName.length; i++) {
			if(arrayName[i] != null) {
				System.out.println(arrayName[i].name + ": " + arrayName[i].marks);
			}
		}
	}
}

class Student {
	int rollNo;
	int marks;
	String name;
}
