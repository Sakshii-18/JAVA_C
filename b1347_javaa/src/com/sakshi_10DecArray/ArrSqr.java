package com.sakshi_10DecArray;

import java.util.Scanner;

public class ArrSqr {
	public void acceptValue(int[] a) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Array Elements :");
		for(int i=0;i<a.length;i++) {
			a[i] = sc.nextInt();
		}
	}
	
	public void sqr(int[] a) {
		System.out.println("Square of array elements : ");
		for(int i=0;i<a.length;i++) {
			System.out.println(a[i] * a[i]);
		}
	}

}
