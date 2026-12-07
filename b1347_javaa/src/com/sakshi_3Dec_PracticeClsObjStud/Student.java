package com.sakshi_3Dec_PracticeClsObjStud;

import java.util.Scanner;

public class Student {
	private String name;
	private int id;
	private int age;
	
	public void setName(String n) {
		name = n;
	}
	
	public String getName() {
		return name;
	}
	
	public void setId(int i) {
		id = i;
	}
	
	public int getId() {
		return id;
	}
	
	public void setAge(int a) {
		age = a;
	}
	
	public int getAge() {
		return age;
	}
	
	public void accepData() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter ID : ");
		setId(sc.nextInt());
		
		System.out.println("Enter Name : ");
		setName(sc.next());
		
		System.out.println("Enter Age : ");
		setAge(sc.nextInt());
		
	}
	
	public void showData() {
		System.out.println("Id : " +getId());
		System.out.println("Name : "+getName());
		System.out.println("Age : " +getAge());
	}

}
