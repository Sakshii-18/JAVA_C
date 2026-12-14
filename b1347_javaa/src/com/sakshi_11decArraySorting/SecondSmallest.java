package com.sakshi_11decArraySorting;

import java.util.Scanner;

public class SecondSmallest {
	public void acceptData(int a[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Array elements : ");
		for (int i = 0; i < a.length; i++) {
			a[i] = sc.nextInt();
		}
	}

	public void secondSmall(int a[]) {
		int small = Integer.MAX_VALUE;
		int ssmall = Integer.MAX_VALUE;

		for (int i = 0; i < a.length; i++) {
			if (a[i] < small) {
				ssmall = small;
				small = a[i];
			} else if (a[i] < ssmall && a[i] != small) {
				ssmall = a[i];
			}
		}
		System.out.println("Second small : " + ssmall);
	}
}