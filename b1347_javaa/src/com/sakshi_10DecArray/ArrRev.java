package com.sakshi_10DecArray;

import java.util.Scanner;

public class ArrRev {
	public void acceptValue(int[] a) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Array elements : ");
		for(int i =0;i<a.length;i++) {
			a[i] = sc.nextInt();
			
		}
	}
	
	public void arrReverse(int[] a) {
		System.out.println("Reversed Array : ");
		for(int i =a.length-1;i>=0;i--) {
			System.out.println(a[i]+" ");
			
		}
		
	}

}
