package com.AnshujGupta;

class JaggedArrayExample{

	public static void main(String args[]) {

		int jaggedArray1[][] = new int[3][];
		jaggedArray1[0] = new int[7];
		jaggedArray1[1] = new int[3];
		jaggedArray1[2] = new int[5];

		for(int i=0; i<jaggedArray1.length; i++) {
			for(int j=0; j<jaggedArray1[i].length; j++) {
				jaggedArray1[i][j] = (int)(Math.random()*10);
				System.out.print(jaggedArray1[i][j] + " ");
			}
			System.out.println();
		}
	}
}