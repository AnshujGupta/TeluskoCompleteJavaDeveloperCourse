package com.AnshujGupta;

public class SecondLargestNumber {
	public static void main(String args[]) {

		//		int[] array = {2,4,7,9,6,2,6,1,9,0};
		//		int[] array = {2,2,2,2};
		//		int[] array = {2};
		//		int[] array = {};
		int[] array = {9,8,7,6,5,4,3,2,1};

		int largestNo = Integer.MIN_VALUE;
		int secondLargestNo = Integer.MIN_VALUE;

		for(int i=0; i<array.length; i++) {
			if(array[i]>largestNo) {
				secondLargestNo = largestNo;
				largestNo = array[i];
			}
			
			if(largestNo>array[i] && array[i]>secondLargestNo) {
				secondLargestNo = array[i];
			}
		}

		if(largestNo != Integer.MIN_VALUE) {
			System.out.println("The largest no. is " + largestNo);
		}
		else {
			System.out.println("There is no largest no.");
			
		}
		if(secondLargestNo != Integer.MIN_VALUE) {
			System.out.println("The second largest no. is " + secondLargestNo);
		}
		else {
			System.out.println("There is no second largest no.");
		}

	}

}
