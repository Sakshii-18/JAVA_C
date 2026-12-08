package com.sakshi_8DecConstructor;

import java.util.Scanner;

public class Car {
	private String cno;
	private String cname;
	private String model;
	private String color;
	private double price;

	public Car() {
		acceptData();
		showData();
	}

	public Car(String cn, String cnm, String m, String col, double p) {
		setCno(cn);
		setCname(cnm);
		setModel(m);
		setColor(col);
		setPrice(p);
		showData();
	}

	public void setCno(String cn) {
		cno = cn;
	}

	public String getCno() {
		return cno;
	}

	public void setCname(String cnm) {
		cname = cnm;
	}

	public String getCname() {
		return cname;
	}

	public void setModel(String m) {
		model = m;
	}

	public String getModel() {
		return model;
	}

	public void setColor(String col) {
		color = col;
	}

	public String getColor() {
		return color;
	}

	public void setPrice(double p) {
		price = p;
	}

	public double getPrice() {
		return price;
	}

	public void acceptData() {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Car Number : ");
		setCno(sc.next());

		System.out.println("Enter Car Name : ");
		setCname(sc.next());

		System.out.println("Enter Model : ");
		setModel(sc.next());

		System.out.println("Enter Color : ");
		setColor(sc.next());

		System.out.println("Enter Price : ");
		setPrice(sc.nextDouble());
	}

	public void showData() {
		System.out.println("----Car Details----");
		System.out.println("Car Number : " + getCno());
		System.out.println("Car Name : " + getCname());
		System.out.println("Car Model : " + getModel());
		System.out.println("Car Color : " + getColor());
		System.out.println("Car Price : " + getPrice());
	}
}