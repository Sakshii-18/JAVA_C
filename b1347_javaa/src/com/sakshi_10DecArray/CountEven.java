package com.sakshi_10DecArray;

import java.util.Scanner;

class CountEven{
//	int arr [] = new int[5];

	public void acceptValue(int[] a) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number in array : ");
		for(int i=0;i<a.length;i++) {
			a[i] = sc.nextInt();
		}
	}
	
	public void display(int[] a) {
		System.out.println("Array elements : ");
		int k =0;
		while(k<a.length) {
			System.out.println(a[k]+ " ");
			k++;
		}
	}
	
	public int count(int[] a) {
		int count = 0;
		System.out.println("Even Numbers");
		for(int i=0;i<a.length;i++) {
			if(a[i]%2 == 0) {
				count++;
				
			}
			
		}
		return count;
		
	}
	
	
	
	
}
