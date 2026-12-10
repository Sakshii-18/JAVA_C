package com.sakshi_10DecArray;

import java.util.Scanner;

public class Arr1 {

	
		Scanner scanner = new Scanner(System.in);

		public static void main(String[] args) {
			Arr1 c1 = new Arr1();
			int arr1[] = new int[5];
			int arr2[] = new int[3];
			int arr3[] = new int[4];
			
			c1.acceptValue(arr2);
			c1.displayValue(arr2);
		}

		public void displayValue(int[] h) {
			int k = 0;
			System.out.println("Value from Array -: ");
			while (k < h.length) {
				System.out.print(h[k] + " ");
				k++;
			}
		}

		public void acceptValue(int[] y) {
			int len = y.length;
			System.out.println(len);
			System.out.println("Enter Value in Array -: ");
			for (int k = 0; k < len; k++) {
				y[k] = scanner.nextInt();
			}
		}
	}

