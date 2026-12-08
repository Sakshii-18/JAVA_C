package com.sakshi_8DecConstructor;

import java.util.Scanner;

public class CountObj {
	private String name;
	static int count = 0;
	
	public CountObj() {
		acceptData();
		count();
		showData();
	}
	
	public CountObj(String n) {
		setName(n);
		count();
		showData();
	}
	
	
	public void setName(String n) {
		name = n;
	}
	public String getName() {
		return name;
	}
	
	public void count() {
		count++;
	}
	
	public void acceptData() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Name : ");
		setName(sc.next());
		
	}
	
	public void showData() {
		System.out.println("Name : " +getName());
		System.out.println("Count : "+count);
	}

}
