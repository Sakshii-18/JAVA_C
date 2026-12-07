package com.sakshi_3Dec_PracticeClsObj;

import java.util.Scanner;

public class BankMain {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Bank b = new Bank();
		b.accept_Data(sc);
		selectChoice(sc, b);
	}

	public static void selectChoice(Scanner sc, Bank b) {
		int choice;
		do {
			System.out.println("Enter choice : \n 1. Withdraw \n 2. Deposite \n 3. Show balance \n 4. Exit");
			choice = sc.nextInt();

			if (choice == 1) {
				System.out.println("Enter amount to withdraw : ");
				double amount = sc.nextDouble();
				b.withdraw(amount, sc);
			} else if (choice == 2) {
				System.out.println("Enter amount to deposite : ");
				double amount = sc.nextDouble();
				b.deposite(amount, sc);
			} else if (choice == 3) {
				b.show_Balance();
			} else if (choice == 4) {
				System.out.println("Exited");
			} else {
				System.out.println("Invalid choice");
			}
		} while (choice != 4);
	}
}