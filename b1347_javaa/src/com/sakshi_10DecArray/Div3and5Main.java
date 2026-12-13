package com.sakshi_10DecArray;

import java.util.Scanner;

public class Div3and5Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of array : ");
		int size = sc.nextInt();
		int arr[] = new int[size];
		Div3and5 d = new Div3and5();
		d.acceptData(arr);
		d.display(arr);
		
	}

}
