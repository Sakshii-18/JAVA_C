package com.sakshi_10DecArray;

public class SmallestMain {
	public static void main(String[] args) {
		int arr[] = new int[5];
		Smallest s = new Smallest();
		s.acceptValue(arr);
		 int min = s.Smallest(arr);
		 System.out.println(min);
		 
	}

}
