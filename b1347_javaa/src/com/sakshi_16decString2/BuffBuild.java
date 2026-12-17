package com.sakshi_16decString2;

public class BuffBuild {
	public static void main(String[] args) {
		StringBuilder stringBuilder;
		StringBuffer stringBuffer;

		String string = new String("Orange is a fruit!");
		StringBuffer stringBuffer2 = new StringBuffer(string);
		System.out.println(stringBuffer2);
//		stringBuffer2.append(33.11);
//		stringBuffer2.setCharAt(5, 'T');
//		stringBuffer2.reverse();
//		stringBuffer2.deleteCharAt(5);
//		stringBuffer2.delete(5, 8);
		stringBuffer2.replace(5, 8, "Mango");
		stringBuffer2.insert(6, 1000);
		System.out.println(stringBuffer2);

	}

}
