package com.sakshi_10DecArray;

import java.util.Scanner;

public class Largest {
	
	public void acceptValue(int a[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Array Elements : ");
		for(int i=0;i<a.length;i++) {
			a[i] = sc.nextInt();
		}
		
	}
	
	public void largest(int a[]) {
		int max = 0;
		for(int i=0;i<a.length;i++) {
			if(a[i]>max) {
				max = a[i];
			}
		}
		System.out.println(max);
	}

}
