package com.sakshi_3Dec_PracticeClsObjStud;

import java.util.Scanner;

public class Book {
	private int bNo;
	private String bName;
	private String bAuthor;
	private int bQty;
	private int publish_yr;
	private double price ;
	private double total;
	
	public void setbNo(int n) {
		bNo = n;
	}
	
	public int getbNo() {
		return bNo;
	}
	
	public void setbName(String name) {
		bName = name;
	}
	
	public String getbName() {
		return bName;
	}
	
	public void setbAuthor(String author) {
		bAuthor = author;
	}
	
	public String getbAuthor() {
		return bAuthor;
	}

	public void setbQty(int qty) {
		bQty = qty;
	}
	
	public int getbQty() {
		return bQty;
	}
	
	public void setYear(int yr) {
		publish_yr = yr;
	}
	
	public int getYear() {
		return publish_yr;
	}
	
	public void setPrice(double p) {
		price = p;
	}
	
	public double getPrice() {
		return price;
	}
	
	public void setTotal(double t) {
		total = t;
	}
	
	public double getTotal() {
		return total;
	}
	
	public void calculateTotal() {
	    double t = getPrice() * getbQty();
	    setTotal(t);
	}
	
	
	public void acceptData() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Book Number : " );
		setbNo(sc.nextInt());
		sc.nextLine();
		
		System.out.println("Enter Book NAme : ");
		setbName(sc.nextLine());
		
		System.out.println("Enter Book Author : ");
		setbAuthor(sc.nextLine());
		
		System.out.println("Enter Book Quantity : ");
		setbQty(sc.nextInt());
		
		System.out.println("publish Year : ");
		setYear(sc.nextInt());
		
		System.out.println("Price : ");
		setPrice(sc.nextDouble());
		
		
	}
	
	public void showData() {
		calculateTotal();
		System.out.println("------Book Details-----");
		System.out.println("Book Number : " +getbNo());
		System.out.println("Book Name : " +getbName());
		System.out.println("Book Author : " +getbAuthor());
		System.out.println("Book Qty : " +getbQty());
		System.out.println("Book Year : " +getYear());
		System.out.println("Price : " +getPrice());
		System.out.println("Total : " +getTotal());
	}
}

