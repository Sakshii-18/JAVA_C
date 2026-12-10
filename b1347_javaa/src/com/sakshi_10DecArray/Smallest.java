package com.sakshi_10DecArray;

import java.util.Scanner;

public class Smallest {
	
	public void acceptValue(int a[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Array Elements : ");
		for(int i=0;i<a.length;i++) {
			a[i] = sc.nextInt();
		}
		
	}
	
	public int Smallest(int a[]) {
		int min = 0;
		for(int i=0;i<a.length;i++) {
			if(a[i]<min) {
				min = a[i];
			}
		}
		return min;
	}

}
