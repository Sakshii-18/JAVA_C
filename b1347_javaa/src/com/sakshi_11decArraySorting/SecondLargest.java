package com.sakshi_11decArraySorting;

import java.util.Scanner;

public class SecondLargest {
	
	public void acceptValue(int a[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Array Elements : ");
		for(int i=0;i<a.length;i++) {
			a[i] = sc.nextInt();
		}
		
	}
	
	public void largest(int a[]) {
		int max = 0;
		int smax = 0;

		for (int i = 0; i < a.length; i++) {
			if (a[i] > max) {
				smax = max;
				max = a[i];
			} else if (a[i] > smax && a[i] != max) {
				smax = a[i];
			}
		}
		System.out.println("Second Largest: " + smax);
	}
}