package com.sakshi_16decString2;

public class HWstring {
	public static void main(String[] args) {
		HWstring s = new HWstring();
		s.pattern();
		s.reverseStr();
		s.pattern2();
		s.removeSp();
		
	}
	
	public void pattern() {
		String s = "ORANge Is A Fruit or a cOlor";
		String res = "";
		//o/p : "Orange Is A Fruit Or A Color"
		for(int i=0;i<=s.length()-1;i++) {
			char ch = s.charAt(i);
			if(i==0  || s.charAt(i-1) == ' ') {
				res += Character.toUpperCase(ch);
			}else {
				res += Character.toLowerCase(ch);
			}
		}
		System.out.println("Result : " +res);
		
		
				
	}
	
	public void reverseStr() {
//		Java is easy O/p : avaJ si ysae
		String s = "Java is easy";
		String res = "";
		String[] words = s.split(" ");
		for (int i = 0; i < words.length; i++) {
			String w = words[i];
			for (int j = w.length() - 1; j >= 0; j--) {
			char ch = w.charAt(j);
			res += ch;
		}
			res += " ";
		}
		System.out.println(res);
		
		
		
	}
	
	public void pattern2() {
//		Java is easy O/p : easy is Java
		String s = "Java is easy";
		String res = "";
		String[] word= s.split(" ");
		
		for(int i =word.length-1;i>=0;i--) {
			String w = word[i];
			System.out.print(w + " ");
		}
	}
	
	public void removeSp() {
		System.out.println();
		String s1 = "Was it a car or a cat I saw";
		String new_s = "";
		String[] s = s1.split(" ");

		for (int i = 0; i <= s.length - 1; i++) {
			String a = s[i];
			new_s += a;
		}
		System.out.println(new_s);
	}
}
	


