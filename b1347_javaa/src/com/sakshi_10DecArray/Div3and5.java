package com.sakshi_10DecArray;

import java.util.Scanner;

public class Div3and5 {

public void acceptData(int[] a) {
    Scanner sc = new Scanner(System.in);

    int i = 0;

    while(i < a.length) {

        System.out.println("Enter number divisible by 3 and 5:");
        int num = sc.nextInt();

        if(num % 3 == 0 && num % 5 == 0) {
            a[i] = num;
            i++;
        }
        else {
            System.out.println("Invalid number! Try again.");
        }
    }
}


	
	public void display(int a[]) {
		System.out.println("Array elements divisible by 3 and 5  : ");
		for(int i =0;i<a.length;i++) {
			System.out.println(a[i]+ " ");
		}
		
	}
	

}
