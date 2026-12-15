package com.sakshi_14Nov2DAarray;

import java.util.Scanner;

public class Arr2 {
	public static void main(String[] args) {
		int arr[] = new int[5];
		Arr2 a = new Arr2();
		a.acceptData(arr);
		a.display(arr);
		
	}
	
	public void acceptData(int a[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter array elements : ");
		for(int i=0;i<a.length;i++) {
			a[i] = sc.nextInt();
			
		}
	}
	
	public void display(int a[]) {
		int odd_count =0; int even_count = 0;
		for(int i =0;i<a.length;i++) {
			if(a[i] %2 == 0) {
				even_count++;
		}else {
			odd_count++;
		}
			
	}
		System.out.println("Even Count : " +even_count+ " Odd Count : " +odd_count);
	}
}

