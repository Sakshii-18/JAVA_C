package com.sakshi_8DecConstructor;

import java.util.Scanner;

public class Laptop {
	private String brand;
	private String color;
	private double price;
	private int ram;
	private int storage;
	
	public Laptop() {
		acceptData();
		showData();
	}
	
	private void setBrand(String b) {
		brand = b;
	}
	private String getBrand() {
		return brand;
	}
	
	private void setColor(String col) {
		color = col;
	}
	private String getColor() {
		return color;
	}
	
	private void setPrice(double p) {
		price = p;
	}
	private double getPrice() {
		return price;
	}
	
	private void setRam(int r) {
		ram = r;
	}
	private int getRam() {
		return ram;
	}
	
	private void setStorage(int s) {
		storage = s;
	}
	private int getStorage() {
		return storage;
	}
	
	public void acceptData() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Brand : ");
		setBrand(sc.next());
		
		System.out.println("Enter Color : ");
		setColor(sc.next());
		
		System.out.println("Enter Price : ");
		setPrice(sc.nextDouble());
		
		System.out.println("Enter Ram : ");
		setRam(sc.nextInt());
		
		System.out.println("Enter Storage : ");
		setStorage(sc.nextInt());
	}
	
	public void showData() {
		System.out.println("----Laptop Detaild----");
		System.out.println("Laptop Brand : " +getBrand());
		System.out.println("Laptop Color : " +getColor());
		System.out.println("Laptop Price : " +getPrice());
		System.out.println("Laptop RAM : " +getRam());
		System.out.println("Laptop Storage : " +getStorage());
	}
}
