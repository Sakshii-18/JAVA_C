package com.sakshi_15decString;

public class StrMethods {
	public static void main(String[] args) {
		String s = "   Shreya's Best friend is Sakshi!!";
		String s2 = "   shreya's Best Friend is sakshi!!";
		int len = s.length();
		System.out.println("Length of String : " + len);
		System.out.println("LowerCase : " + s.toLowerCase());
		System.out.println("UpperCase : " + s.toUpperCase());
		System.out.println("Index Of : " + s.indexOf('a'));
		System.out.println("Index Of from 6th index : " + s.indexOf('a', 6));
		System.out.println("Last index of : " + s.lastIndexOf('a'));
		System.out.println("lenth before trim : " + s.length());
		System.out.println("lenth after trim : " + s.trim().length());
		System.out.println("concat : " + s.concat("Fact"));
		System.out.println("before ignore case : " + (s == s2));
		System.out.println("before ignore case : " + (s.equals(s2)));
		System.out.println("After ignore case : " + (s.equalsIgnoreCase(s2)));
		System.out.println("replace e to t : " + s.replace('e', 't'));

		System.out.println("Replace word : " + s.replace("Best", "Close"));
		System.out.println();
		System.out.println("Contains Sakshi : " + s.contains("Sakshi"));
		System.out.println("Ends with !! : " + s.endsWith("!!"));
		System.out.println("Starts with Shreya : " + s.startsWith("Shreya"));

		String[] ss = s.trim().split(" ");
		for (String str : ss) {
			System.out.println(str);
		}

		System.out.println("Substring from 3 : " + s.substring(3));
		System.out.println("Substring 3 to 11 : " + s.substring(3, 11));
		
		char ch[] = s.toCharArray();
		System.out.println(ch);

		String t1 = "";
		System.out.println("t1 length : " + t1.length());
		System.out.println("t1 isBlank : " + t1.isBlank());
		System.out.println("t1 isEmpty : " + t1.isEmpty());

		String t2 = " ";
		System.out.println("t2 length : " + t2.length());
		System.out.println("t2 isBlank : " + t2.isBlank());
		System.out.println("t2 isEmpty : " + t2.isEmpty());

		int y = 100;
		System.out.println("y : " + y);
		String s3 = String.valueOf(y);
		System.out.println("String valueOf : " + s3);
	
	}
}