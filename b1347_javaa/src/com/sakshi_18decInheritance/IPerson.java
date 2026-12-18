package com.sakshi_18decInheritance;

import java.util.Scanner;

public class IPerson {
	String name;
	int age;
	public static Scanner sc = new Scanner(System.in);
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	
	public IPerson() {
//		acceptPersonData();
//		displayPerson();
	}
	
	public void acceptPersonData() {
		System.out.println("Enter Person Name : ");
		setName(sc.nextLine());
		
		System.out.println("Enter PErson Age :");
		setAge(sc.nextInt());
		
	}
	
	public void displayPerson() {
		System.out.println("Person Name : " +getName());
		System.out.println("Person Age : " +getAge());
	}

}
