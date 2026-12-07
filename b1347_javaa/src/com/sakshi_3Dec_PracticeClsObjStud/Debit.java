package com.sakshi_3Dec_PracticeClsObjStud;

import java.util.Scanner;

public class Debit {
	private int tid;
	private double bal;
	private double amt;
	private String type;
	private int pin;
	private boolean status;
	private double total_bal;
	
	public void setTid(int id) {
		tid = id;
	}
	public int getTid() {
		return tid;
	}
	
	
	public void setBal(double ba) {
		bal = ba;
	}
	public double getBal() {
		return bal;
	}
	
	public void setAmt(double a) {
		amt = a;
	}
	public double getAmt(){
		return amt;
	}
	
	public void setType(String t) {
		type = t;
	}
	public String getType() {
		return type;
	}
	
	public void setPin(int p) {
		pin = p;
	}
	public int getPin() {
		return pin;
	}
	
	public void setStatus(boolean s) {
		status =s;
	}
	public boolean getStatus(){
		return status;
	}
	
	public void setTotalBal(double tb) {
		total_bal = tb;
	}
	public double getTotalBal() {
		return total_bal;
	}
	
	public void total_bal() {
		setTotalBal(getBal() - getAmt());
	}
	
	public void accetData() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Id : ");
		setTid(sc.nextInt());
		
		System.out.println("Enter total A/C Balance : ");
		setBal(sc.nextDouble());

		System.out.println("Enter Amount to withdraw : ");
		setAmt(sc.nextDouble());
		sc.nextLine(); 

		System.out.println("Enter Account Type [Saving/Current] : ");
		setType(sc.nextLine());

		System.out.println("Enter PIN : ");
		setPin(sc.nextInt());

		System.out.println("Enter Status (true/false) : ");
		setStatus(sc.nextBoolean());
	}
	
	public void showData() {
		total_bal();
		System.out.println("------Debit Details-----");
		System.out.println("Transaction ID : " + getTid());
		System.out.println("Balance : " + getBal());
		System.out.println("Debit Amount : " + getAmt());
		System.out.println("Transaction Type : " + getType());
		System.out.println("PIN : " + getPin());
		System.out.println("Status : " + getStatus());
		System.out.println("Total Balance : " + getTotalBal());
	}
}
