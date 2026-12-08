package com.sakshi_8DecConstructor;

import java.util.Scanner;

public class Book {
	private String bname;
	private String author;
	private double price;
	private int publish_yr;
	private String genre;

	public Book() {
		acceptData();
		showData();
	}

	public Book(String bn, String a, double p, int py, String g) {
		setBname(bn);
		setAuthor(a);
		setPrice(p);
		setPublish_yr(py);
		setGenre(g);
		showData();
	}

	public void setBname(String bn) {
		bname = bn;
	}

	public String getBname() {
		return bname;
	}

	public void setAuthor(String a) {
		author = a;
	}

	public String getAuthor() {
		return author;
	}

	public void setPrice(double p) {
		price = p;
	}

	public double getPrice() {
		return price;
	}

	public void setPublish_yr(int py) {
		publish_yr = py;
	}

	public int getPublish_yr() {
		return publish_yr;
	}

	public void setGenre(String g) {
		genre = g;
	}

	public String getGenre() {
		return genre;
	}

	public void acceptData() {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Book Name : ");
		setBname(sc.next());

		System.out.println("Enter Author : ");
		setAuthor(sc.next());

		System.out.println("Enter Price : ");
		setPrice(sc.nextDouble());

		System.out.println("Enter Publish Year : ");
		setPublish_yr(sc.nextInt());

		System.out.println("Enter Genre : ");
		setGenre(sc.next());
	}

	public void showData() {
		System.out.println("----Book Details----");
		System.out.println("Book Name : " + getBname());
		System.out.println("Book Author : " + getAuthor());
		System.out.println("Book Price : " + getPrice());
		System.out.println("Book Publish Year : " + getPublish_yr());
		System.out.println("Book Genre : " + getGenre());
	}
}