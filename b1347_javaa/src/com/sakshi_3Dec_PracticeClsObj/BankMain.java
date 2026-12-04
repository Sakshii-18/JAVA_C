package com.sakshi_3Dec_PracticeClsObj;

import java.util.Scanner;

class Bank{
	private double balance;
	String name ;
	long acNo;
	String acType;
	int pin;
	
	public void set_bal(double amt) {
		balance =  amt;
	}
	
	public double get_bal() {
		return balance;
	}
	
	public void accept_Data(Scanner sc) {
		System.out.println("Enter Account Holder NAme : ");
		name = sc.next();
		
		System.out.println("Enter Account Number : ");
		acNo = sc.nextLong();
		
		System.out.println("Enter Account Type [Saving/Current] : ");
		acType = sc.next();
		
		System.out.println("Enter Account Total Balance  : ");
		double amt = sc.nextDouble();
		
		if (acType.equals("Saving") && amt >= 500) {
			set_bal(amt);
		} else if (acType.equals("Current") && amt >= 1000) {
			set_bal(amt);
		} else {
			System.out.println("Insufficient initial balance! (Min 500 for Saving, 1000 for Current)");
		}
		
		System.out.println("Enter Pin : ");
		pin = sc.nextInt();
		
	}
	
	public void show_Balance() {
		System.out.println("Acccount Name : " +name);
		System.out.println("Acccount Number : " +acNo);
		System.out.println("Acccount Type : " +acType);
		System.out.println("Acccount Total Balance : " + get_bal());
	}
	
	public void deposite(double amount) {
		if(amount <= 0) {
			System.out.println("Invalid amount");
		}else {
			set_bal(get_bal() + amount);
			
		}
		
	}
	
	public void withdraw(double amount,Scanner sc) {
		if(amount >= balance){
			System.out.println("Insufficient Balance!!");
		}else if(amount <= 0) {
			System.out.println("Invalid input");
		}else {
			System.out.println("Enter  Pin :");
			int pin2 = sc.nextInt();
			if(pin == pin2) {
				set_bal(get_bal() - amount);
			System.out.println("Total BAlance after deposite :"+get_bal());
			}else {
				System.out.println("Invalid Pin");
			}
		}
	}
}

public class BankMain {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Bank b = new Bank();
		b.accept_Data(sc);
		selectChoice(sc,b);
		
		
	}
		public static void selectChoice(Scanner sc,Bank b) {
		int choice;
		do {
		System.out.println("Enter choice : 1. Withdarw \n 2. Deposite \n 3.Show balance \n 4.Exit");
		choice = sc.nextInt();
		
		
		if(choice == 1) {
			System.out.println("Enter amount to withdraw : ");
			double amount = sc.nextDouble();
			System.out.println("Enter pin :");
			b.withdraw(amount,sc);
			
		}else if(choice == 2) {
			System.out.println("Enter amount to deposite :");
			double amount = sc.nextDouble();
			b.deposite(amount);
			}else if(choice == 3) {
				b.show_Balance();
			}else if(choice == 4) {
				System.out.println("Exited");
			}else {
				System.out.println("Invalid choice");
			}
		}while(choice !=4);
	}
}



