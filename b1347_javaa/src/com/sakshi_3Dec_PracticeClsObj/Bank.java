package com.sakshi_3Dec_PracticeClsObj;

import java.util.Scanner;

class Bank {
	private double balance;
	private String name;
	private long acNo;
	private String acType;
	private int pin;

	public void setBal(double amt) {
		balance = amt;
	}

	public double getBal() {
		return balance;
	}

	public void setName(String n) {
		name = n;
	}

	public String getName() {
		return name;
	}

	public void setacNo(long no) {
		acNo = no;
	}

	public long getacNo() {
		return acNo;
	}

	public void setacType(String type) {
		acType = type;
	}

	public String getacType() {
		return acType;
	}

	public void setPin(int p) {
		pin = p;
	}

	public int getPin() {
		return pin;
	}

	public void accept_Data(Scanner sc) {
		System.out.println("Enter Account Holder NAme : ");
		setName(sc.nextLine());

		System.out.println("Enter Account Number : ");
		setacNo(sc.nextLong());

		System.out.println("Enter Account Type [Saving/Current] : ");
		setacType(sc.next());

		while (true) {
			System.out.println("Enter Account Total Balance : ");
			double amt = sc.nextDouble();

			if (getacType().equals("Saving") && amt >= 500) {
				setBal(amt);
				break;
			} else if (getacType().equals("Current") && amt >= 1000) {
				setBal(amt);
				break;
			} else {
				System.out.println("Insufficient balance!Min 500 for Saving, 1000 for Current");
			}
		}

		System.out.println("Enter Pin : ");
		setPin(sc.nextInt());
	}

	public void show_Balance() {
		System.out.println("Account Name : " + getName());
		System.out.println("Account Number : " + getacNo());
		System.out.println("Account Type : " + getacType());
		System.out.println("Account Total Balance : " + getBal());
	}

	public void deposite(double amount, Scanner sc) {
		if (amount <= 0) {
			System.out.println("Invalid amount");
		} else {
			System.out.println("Enter Pin : ");
			int pin2 = sc.nextInt();
			if (getPin() == pin2) {
				setBal(getBal() + amount);
				System.out.println("Total Balance after deposite : " + getBal());
			} else {
				System.out.println("Invalid Pin");
			}
		}
	}

	public void withdraw(double amount, Scanner sc) {
		double rem = getBal() - amount;

		if (amount <= 0) {
			System.out.println("Invalid input");
		} else if (amount > getBal()) {
			System.out.println("Insufficient Balance!!");
		} else if (getacType().equalsIgnoreCase("Saving") && rem < 500) {
			System.out.println("Cannot withdraw! Minimum balance Rs. 500 required for Saving.");
		} else if (getacType().equalsIgnoreCase("Current") && rem < 1000) {
			System.out.println("Cannot withdraw! Minimum balance Rs. 1000 required for Current.");
		} else {
			System.out.println("Enter Pin : ");
			int pin2 = sc.nextInt();
			if (getPin() == pin2) {
				setBal(rem);
				System.out.println("Total Balance after withdraw : " + getBal());
			} else {
				System.out.println("Invalid Pin");
			}
		}
	}
}