package com.sakshi_14Nov2DAarray;

import java.util.Scanner;

public class Netflix {
	private int id;
	private String name;
	private String plan_tier;
	private double sub_amt;
	private int share_limit;
	
	public Netflix() {
		
	}
	
	public Netflix(int id, String name, String plan_tier, double sub_amt, int share_limit) {
		this.id = id;
		this.name = name;
		this.plan_tier = plan_tier;
		this.sub_amt = sub_amt;
		this.share_limit = share_limit;
	}

	public static Netflix n[] = new Netflix[2];
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getPlan_tier() {
		return plan_tier;
	}
	public void setPlan_tier(String plan_tier) {
		this.plan_tier = plan_tier;
	}
	public double getSub_amt() {
		return sub_amt;
	}
	public void setSub_amt(double sub_amt) {
		this.sub_amt = sub_amt;
	}
	
	public int getShare_limit() {
		return share_limit;
	}
	public void setShare_limit(int share_limit) {
		this.share_limit = share_limit;
	}
	
	public static Scanner sc = new Scanner(System.in);
	
	public void acceptData() {
		System.out.println("Enter your Netflix id : ");
		setId(sc.nextInt());
		
		System.out.println("Enter your Netflix name : ");
		setName(sc.next());
		
		System.out.println("Enter your Netflix Plan tier [basic/premium] : ");
		setPlan_tier(sc.next());
		
		System.out.println("Enter your Netflix subscription amount : ");
		setSub_amt(sc.nextDouble());
		
		System.out.println("Enter share limit : ");
		setShare_limit(sc.nextInt());
	}
	
	
	public void display() {
		System.out.println("Netflix [id=" + id + ", name=" + name + ", plan_tier=" + plan_tier + ", sub_amt=" + sub_amt + ", Share limit = " +share_limit+ "]");
	}
	
	public void sortSub_amt() {
		for(int i =0;i<n.length;i++) {
			for(int j=i+1;j<n.length;j++) {
				if(n[i].getSub_amt() < n[j].getSub_amt()) {
					Netflix temp = n[i];
					n[i] = n[j];
					n[j] = temp;
				}
			}
		}
	}
	
	public static void enterData() {
		for(int i =0;i<n.length;i++) {
			n[i] = new Netflix();
			n[i].acceptData();
		}
		
	}
	
	public static void showData() {
		for(int i =0;i<n.length;i++) {
			n[i].display();
		}
	}

}
