package com.sakshi_14Nov2DAarray;

public class NetflixMain {
	public static void main(String[] args) {
		Netflix n = new Netflix();
		Netflix.enterData();
		Netflix.showData();
		n.sortSub_amt();
		System.out.println("\n--- Sorted Netflix Plans by amount (High to Low) ---");
		Netflix.showData();
	}

}
