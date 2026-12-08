package com.sakshi_8DecConstructor;

import java.util.Scanner;

public class Employee {
	private int eno;
	private String name;
	private String dept;
	private double salary;
	
	public Employee(int no , String name , String dept , double salary) {
		setNo(no);
		setName(name);
		setDept(dept);
		setSalary(salary);
		showData();
	}
	public void setNo(int n) {
		eno = n;
	}
	public int getNo() {
		return eno;
	}
	
	public void setName(String nm) {
		name = nm;
	}
	public String getName() {
		return name;
	}
	
	public void setDept(String d) {
		dept =d;
	}
	public String getDept() {
		return dept;
	}
	
	public void setSalary(double s) {
		salary = s;
	}
	public double getSalary() {
		return salary;
	}
	
	public void acceptData() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Employee No : ");
		setNo(sc.nextInt());
		
		System.out.println("Enter Employee NAme : ");
		setName(sc.next());
		
		System.out.println("Enter Employee Dept : ");
		setDept(sc.next());
		
		System.out.println("Enter Employee Salary : ");
		setSalary(sc.nextDouble());
	}
	
	public void showData() {
		System.out.println("----Employee Details!!-----");
		System.out.println("Employee Number : " +getNo());
		System.out.println("Employee Name : " +getName());
		System.out.println("Employee DEpartment : " +getDept());
		System.out.println("Employee Salary : " +getSalary());
	}
}
