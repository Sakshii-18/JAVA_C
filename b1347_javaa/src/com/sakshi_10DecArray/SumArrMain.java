package com.sakshi_10DecArray;

public class SumArrMain {
	public static void main(String[] args) {
		int arr[] = new int[5];
		SumArr s = new SumArr();
		s.acceptData(arr);
		int result = s.sum(arr);
		System.out.println("Sum of Array Elements : " +result);
		
	}

}
