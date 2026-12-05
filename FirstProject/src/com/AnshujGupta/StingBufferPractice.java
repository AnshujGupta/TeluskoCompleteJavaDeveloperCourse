package com.AnshujGupta;

public class StingBufferPractice {
	public static void main(String a[]) {

		StringBuffer sb = new StringBuffer("Anshuj");
		
		System.out.println(sb.capacity());
		System.out.println(sb.length());
		
		System.out.println(sb + " PLUS");	//wrong approach
		System.out.println(sb.append(" appended string"));
		
		String s1 = "Gupta";
		s1 = s1 + sb;
		System.out.println(s1); 
		
		String s2 = sb.toString();
		
		System.out.println("****************");
		StringBuffer sb2 = new StringBuffer();
		sb2 = sb2.append("helloaaaaaaaaaaaa");
		System.out.println(sb2.capacity());
	}
}
