package com.sakshi_15decString;

public class StMemory {
	public static void main(String[] args) {
		String s1 = "Sakshi";
		String s2 = "Sakshi";
		System.out.println(s1 == s2); //compares ref
		System.out.println(s1.equals(s2)); //compares content
		
		System.out.println("new obj : ");
		String t1 = new String("Sakshi");
		String t2 = new String("Sakshi");
		System.out.println(t1 == t2);
		System.out.println(t1.equals(t2));
	}

}
