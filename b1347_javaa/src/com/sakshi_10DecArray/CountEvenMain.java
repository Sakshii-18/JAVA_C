package com.sakshi_10DecArray;

public class CountEvenMain {
		public static void main(String[] args) {
			CountEven e = new CountEven();
			int arr[]=new int[5];
			e.acceptValue(arr);
			e.display(arr);
			int cnt = e.count(arr);
			System.out.println("Count of even : " +cnt);
		}
		

	}



