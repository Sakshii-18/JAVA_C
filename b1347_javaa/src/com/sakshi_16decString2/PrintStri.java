package com.sakshi_16decString2;

import java.util.Scanner;

public class PrintStri {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any string :");
		String s = sc.nextLine();
		System.out.println(s);
		PrintStri p = new PrintStri();
		p.printVowels(s);
	}
		//vowels of stringg
		
		public void printVowels(String str) {
			String vowels = "AEIOUaeiou";
			int count = 0;
			for(int i=0;i<str.length();i++) {
				char ch = str.charAt(i);
//				if(ch=='a' || ch == 'e' || ch == 'i'|| ch == 'o' || ch == 'u') {
				if(vowels.contains(ch + "")) {	
					System.out.println(ch);
					count++;
				}
				}
			System.out.println(count);
			}

	}

