package com.sakshi_14Nov2DAarray;

import java.util.Scanner;

public class Arr3 {
	public static void main(String[] args) {
		int arr[] = new int[5];
		int new_arr[] = new int[arr.length];
		Arr3 a = new Arr3();
		a.acceptData(arr);
		a.display(arr);
		a.copy(arr, new_arr);
		int copy[] = a.copyReturn(arr, new_arr);
		a.display(copy);
		a.lefttoright(arr);
		a.righttoleft(arr);
		a.kPos(arr);
		
		a.reverseArr(arr);
		a.display(arr);
		
				
	}
	
	public void acceptData(int a[] ){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Array Elements : ");
		for(int i=0;i<a.length;i++) {
			a[i] = sc.nextInt();
			}
	}
	
	public void display(int a[]) {
		System.out.println("Array elements : ");
		for(int i=0;i<a.length;i++) {
			System.out.println(a[i]+" ");
		}
	}
	
	public void copy(int a[] , int b[]) {
		for(int i=0;i<a.length;i++) {
			b[i] = a[i];
		}
		display(b);
	}

	public int[] copyReturn(int a[] , int b[]) {
		System.out.println("Return copy array :");
		for(int i=0;i<a.length;i++) {
			b[i] = a[i];
		}
		return b;
	}
	
	public void lefttoright(int a[]) {
		System.out.println("Array elements left to right");
		for(int ar : a) {
			System.out.println(ar + " ");
		}
	}
	
	public void righttoleft(int a[]) {
		System.out.println("Array elements right to left ");
		for(int i=a.length-1; i>=0 ; i--) {
			System.out.println(a[i] + " ");
		}
	}
	
	public void kPos(int a[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any position from where u wanna start printing array :");
		int pos = sc.nextInt();
		System.out.println("Array elements :");
		for(int i=pos;i<a.length;i++) {
			System.out.println(a[i]);
		}
		for(int i=0;i<pos;i++) {
			System.out.println(a[i]);
		}
	}
	
	public void reverseArr(int a[]) {
		int i =0; int temp;
		int j = a.length-1;
		while(i<j) {
			temp = a[i];
			a[i] = a[j];
			a[j] = temp;
			i++;
			j--;
		}
	}

}
