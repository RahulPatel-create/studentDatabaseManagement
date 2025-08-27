package com.student.bean;

public class Students {
	
	private int roll_no;
	private String name;
	private String class_name;
	
	public Students(String name, String class_name, int roll_no) {
		this.roll_no=roll_no;
		this.name=name;
		this.class_name=class_name;
	}
	
	public int getRollNO() {
		return roll_no;
	}
	public String getName() {
		return name;
	}
	public String getClass_name() {
		return class_name;
	}
	
	public void setRollNO(int roll_no) {
		this.roll_no=roll_no;
	}
	public void setName(String name) {
		this.name=name;
	}
	public void setClass_name(String class_name) {
		this.class_name=class_name;
	}
}
