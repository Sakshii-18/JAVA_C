package com.sakshi_11decArraySorting;

import java.util.Scanner;

public class SortArrAsc {
	public static void main(String[] args) {
		SortArrAsc s = new SortArrAsc();
		int arr[] = new int[5];
		s.acceptData(arr);
		s.display(arr);
		s.sortArr(arr);
		s.display(arr);
		s.sortArrDesc(arr);
		s.display(arr);
		

	}
		public void acceptData(int a[]) {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter Array elements : ");
			for(int i=0;i<a.length;i++) {
				a[i] = sc.nextInt();
			}
		}
		
		public void display(int a[]) {
			System.out.println("Array Elements : ");
			for(int i=0;i<a.length;i++) {
				System.out.print(a[i] + " ");
			}
		}
		
		public void sortArr(int a[]) {
			for(int i =0;i<a.length;i++) {
				for(int j=i+1;j<a.length;j++) {
					if(a[i] > a[j]) {
						int temp = a[i];
						a[i] = a[j];
						a[j] = temp;
					}
				}
			}
		}
			
			public void sortArrDesc(int a[]) {
				for(int i =0;i<a.length;i++) {
					for(int j=i+1;j<a.length;j++) {
						if(a[i] < a[j]) {
							int temp = a[i];
							a[i] = a[j];
							a[j] = temp;
						}
					}
				}
		}
		
		
		


}
	

