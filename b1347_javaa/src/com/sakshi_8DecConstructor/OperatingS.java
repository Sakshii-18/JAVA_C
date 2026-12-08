package com.sakshi_8DecConstructor;

import java.util.Scanner;

public class OperatingS {
	private String name;
	private double version;
	private String devName;
	
	public OperatingS() {
		acceptData();
		showData();
	}
	
	public OperatingS(String name, double ver, String dName) {
		setName(name);
		setVersion(ver);
		setDevName(dName);
		showData();
	}

	public void setName(String n) {
		name = n;
	}

	public String getName() {
		return name;
	}

	public void setVersion(double v) {
		version = v;
	}

	public double getVersion() {
		return version;
	}

	public void setDevName(String dn) {
		devName = dn;
	}
	public String getDevName() {
		return devName;
	}
	
	public void acceptData() {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter OS name : ");
		setName(sc.next());
		
		System.out.println("Enter Os version : ");
		setVersion(sc.nextDouble());
		
		System.out.println("Enter OS Devloper Name :");
		setDevName(sc.next());
		
	}
	
	public void showData() {
		System.out.println("---OS Details---");
		System.out.println("OS Name : " +getName());
		System.out.println("OS Version : " +getVersion());
		System.out.println("Os Devloper Name : " +getDevName());
	}

}
