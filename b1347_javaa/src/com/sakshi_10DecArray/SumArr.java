package com.sakshi_10DecArray;

import java.util.Scanner;

public class SumArr {
	public void acceptData(int a[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter array elements : ");
		for(int i=0;i<a.length;i++) {
			a[i] = sc.nextInt();
			
		}
		
		
	}
	int sum = 0;
	public int sum(int a[]) {
		for(int i =0;i<a.length;i++) {
			sum +=a[i];
		}
		return sum;
	}

}
