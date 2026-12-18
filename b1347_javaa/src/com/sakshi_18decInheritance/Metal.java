package com.sakshi_18decInheritance;

import java.util.Scanner;

public class Metal {
	private String name;
	private String color;
	private double weight;
	private Scanner sc = new Scanner(System.in);
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getColor() {
		return color;
	}
	public void setColor(String color) {
		this.color = color;
	}
	public double getWeight() {
		return weight;
	}
	public void setWeight(double weight) {
		this.weight = weight;
	}
	
	public void enterMetalData() {
		System.out.println("Enter Metal Name :");
		setName(sc.nextLine());
		
		System.out.println("Enter Metal Color :");
		setColor(sc.nextLine());
		
		System.out.println("Enter Metal Weight :");
		setWeight(sc.nextDouble());
		
	}
	
	public void displayMetalData() {
		System.out.println("---Metal Data---");
		System.out.println("Metal Name : " +getName());
		System.out.println("Metal Color : " +getColor());
		System.out.println("Metal Weight :" +getWeight());
		System.out.println();
	}
	

}
