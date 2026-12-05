package com.AnshujGupta;

import java.util.Arrays;

class ArrayExample{
	public static void main(String args[]) {
		
		int array1[] = {1,2,3,6,5};
		int array2[] = new int[5];
		
		int array3[][] = {{1,2,3}, {1,2}};
		int array4[][] = new int[3][4];
		
		for(int a[]: array4) {
			for(int b: a) {
				b = (int)(Math.random()*10);
				System.out.print(b + " ");
			}
			System.out.println();
		}
		
		int array5[][] = new int[4][];
		array5[0] = new int[3];
		Arrays.sort(array1);
		for(int a: array1) {
			System.out.println(a);
		}
	}
}