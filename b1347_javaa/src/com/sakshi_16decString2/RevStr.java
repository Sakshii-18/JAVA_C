package com.sakshi_16decString2;

public class RevStr {
	public static void main(String[] args) {
		String s = "Java is Object Orieneted";
		RevStr r = new RevStr();
		r.revSt(s);
		r.countSpace(s);
		r.lowerCaser(s);
		r.upperCase(s);
		

	}
	
	public void revSt(String str) {
		for(int i = str.length()-1;i>=0;i--) {
			System.out.print(str.charAt(i)+ "");
			
		}
	}
	
	public void lowerCaser(String str) {
		System.out.println("lower case str (using func): "+str.toLowerCase());
		String res = "";
		for(int i =0;i<str.length();i++) {
			char ch = str.charAt(i);
			if(ch >= 'A' && ch <= 'Z') {
				ch = (char)(ch+32);
			}
			res += ch;
		}
		System.out.println("lower case :"+res);
	}
	
	public void upperCase(String str) {
		String res = "";
		for(int i =0;i<=str.length()-1;i++) {
			char ch = str.charAt(i);
			if(ch >= 'a' && ch <= 'z') {
				res += (char)(ch-32);
			}
		}
		System.out.println("Upper case : " +res);
	}
	
	public void countSpace(String str) {
		int count =0;
		for(int i=0;i<str.length()-1;i++) {
			char ch = str.charAt(i);
			if(ch == ' ') {
				count++;
			}
		}
		
		System.out.println("Count : " +count);
	}
}
