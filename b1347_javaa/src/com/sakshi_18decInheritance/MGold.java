package com.sakshi_18decInheritance;

import java.util.Scanner;

public class MGold extends Metal{
	private int carat;
	private double pricePerGram;
	
	private Scanner sc = new Scanner(System.in);
	
	public int getCarat() {
		return carat;
	}
	public void setCarat(int carat) {
		this.carat = carat;
	}


	public double getPricePerGram() {
		return pricePerGram;
	}
	public void setPricePerGram(double pricePerGram) {
		this.pricePerGram = pricePerGram;
	}


	public void acceptGold() {
		enterMetalData();
		System.out.println("Enter Gold carat : ");
		setCarat(sc.nextInt());
		
		System.out.println("Enter Gold price per gram :");
		setPricePerGram(sc.nextDouble());
	}
	
	public void displayGold() {
		displayMetalData();
		System.out.println("---Gold Data---");
		System.out.println("Carat : "+getCarat());
		System.out.println("Price per gram :"+getPricePerGram());
	}


}
