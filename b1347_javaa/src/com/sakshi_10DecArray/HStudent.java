//Homework

package com.sakshi_10DecArray;

import java.util.Scanner;

public class HStudent {
	private int rno;
	private String name;
	private String clss;
	private char div;
	private double fees;
	
	public HStudent() {
//		acceptData();
//		display();
	}
	
	public HStudent(int roll , String nm , String classs , char divv , double fee)
	{
		setRno(roll);
		setName(nm);
		setCls(classs);
		setDiv(divv);
		setFees(fee);
//		display();
	}
	public void setRno(int no) {
		rno = no;
	}
	public int getRno() {
		return rno;
	}
	
	public void setName(String nm) {
		name = nm;
	}
	public String getName() {
		return name;
	}
	
	public void setCls(String c) {
		clss = c;
	}
	public String getCls() {
		return clss;
	}
	
	public void setDiv(char d) {
		div = d;
	}
	public char getDiv() {
		return div;
	}
	
	public void setFees(double fee) {
		fees = fee;
	}
	public double getFees() {
		return fees;
	}
	
	private static HStudent s[] = new HStudent[2];
	public static void enterStudData() {
		for(int i =0;i<s.length;i++) {
			s[i] = new HStudent();
			s[i].acceptData();
		}
	}
	
	public static void displayStud() {
		int k = 0;
		while(k<s.length) {
			s[k].display();
			k++;
		}
	}
	public void acceptData()
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Roll number : ");
		setRno(sc.nextInt());
		
		System.out.println("Enter NAme : ");
		setName(sc.next());
		
		System.out.println("Enter Class : ");
		setCls(sc.next());
		
		System.out.println("Enter Div : ");
		setDiv(sc.next().charAt(0));
		
		System.out.println("Enter fees : ");
		setFees(sc.nextDouble());
	}
	
	public void display() {
		System.out.println("--- Student details ---");
		System.out.println("Roll No : " +getRno());
		System.out.println("Name : " +getName());
		System.out.println("Class : " +getCls());
		System.out.println("Div : " +getDiv());
		System.out.println("Fees : " +getFees());
	}
}
