package com.sakshi_1DecClsObj;

import java.util.Scanner;

class Stud{
	String name;
	int age;
	
	public void acceptData() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Name : ");
		name = sc.next();
		
		System.out.println("Enter Age :");
		age = sc.nextInt();
	}
	
	public void showData() {
		System.out.println("Name : "+name);
		System.out.println("Age : "+age);
	}
}
public class Student {
	public static void main(String[] args) {
		Stud s = new Stud();
		s.name = "Sakshi";
		s.age = 20;
		
		
		System.out.println("Name : "+s.name);
		System.out.println("Age : "+s.age);
		System.out.println();
		Stud s2 = new Stud();
		s2.acceptData();
		s2.showData();
	}

}
