package com.sakshi_11decArraySorting;

import java.util.Scanner;

public class Employee {
	private int eid;
	private String ename;
	private String dept;
	private double salary;
	public static Employee e[] = new Employee[2];
	
	public int getEid() {
		return eid;
	}
	public void setEid(int eid) {
		this.eid = eid;
	}
	public String getEname() {
		return ename;
	}
	public void setEname(String ename) {
		this.ename = ename;
	}
	public String getDept() {
		return dept;
	}
	public void setDept(String dept) {
		this.dept = dept;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	
	public void acceptData() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Employee ID: ");
        this.eid = sc.nextInt();
        sc.nextLine(); 

        System.out.print("Enter Employee Name: ");
        this.ename = sc.nextLine();

        System.out.print("Enter Department: ");
        this.dept = sc.nextLine();

        System.out.print("Enter Salary: ");
        this.salary = sc.nextDouble();
    }

    public void display() {
        System.out.println("ID: " + eid + " | Name: " + ename + " | Dept: " + dept + " | Salary: " + salary);
    }
    
	
	public static void entertData() {
		for(int i =0;i<e.length;i++) {
			e[i] = new Employee();
			e[i].acceptData();
		}
	}
	
	public static void show() {
		int k=0;
		while(k<e.length) {
			e[k].display();
			k++;
		}
	}

}
