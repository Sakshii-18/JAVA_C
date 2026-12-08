package com.sakshi_8DecConstructor;

import java.util.Scanner;

public class Student {
	private String name;
	
	public Student() {
		acceptData();
		showData();
	}
	
	public Student(String name) {
		setName(name);
		 showData();
	}
	
	public void setName(String n) {
		name = n;
	}
	public String getName() {
		return name;
	}
	
	public void acceptData() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter NAme : ");
		setName(sc.next());
	}
	
	public void showData() {
		System.out.println("NAme : " +getName());
	}

}
