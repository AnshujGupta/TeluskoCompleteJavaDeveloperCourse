package com.AnshujGupta;

import java.util.Scanner;

public class TextPatternPrint {

	public static void main(String a[]) {

		String userString = "blue";

//		for (int i = 0; i < userString.length(); i++) {
//			for (int j = 0; j <= i; j++) {
//				System.out.print(userString.charAt(i));
//			}
//			System.out.println();
//		}
		
		for (char x = 'e'; x >= 'a'; x--) {
			for (char y = 'a'; y <= x; y++) {
				System.out.print(y);
			}
			System.out.println();
		}
		
		
	}
}
