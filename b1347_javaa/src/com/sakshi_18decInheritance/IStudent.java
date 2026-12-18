package com.sakshi_18decInheritance;

public class IStudent extends IPerson {
	String course;

	public IStudent() {
		
//		acceptData();
//		display();
	}
	
	
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	
	public void acceptData() {
		acceptPersonData();
		System.out.println("Enter Student Course : ");
		setCourse(sc.next());
	}
	
	public void display() {
		displayPerson();
		System.out.println("Student Course : " +getCourse());
		
	}

}
