package com.sakshi_10DecArray;

import java.util.Scanner;

public class Prime {
	public void acceptValue(int[] a) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter elements in array : ");
		for(int i=0;i<a.length;i++) {
			a[i] = sc.nextInt();
		}
	}
	
	public void prime(int[] a) {
		System.out.println("Prime numbers from array : ");
		
		for(int i=0;i<a.length;i++) {
			int count =0;
			for(int j=1;j<=a[i];j++) {
				if(a[i] % j ==0) {
					count++;
				}
			}
			if(count == 2) {
				System.out.println(a[i]);
			}
		}
		
	}

}
