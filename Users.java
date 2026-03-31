package com.usersortbyage;

public class Users implements Comparable<Users> {
	private String name;
	private int Age;
	private String adrs;
	public Users(String name, int age, String adrs) {
		super();
		this.name = name;
		Age = age;
		this.adrs = adrs;
	}
	@Override
	public String toString() {
		return "Users [name=" + name + ", Age=" + Age + ", adrs=" + adrs + ", getClass()=" + getClass()
				+ ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return Age;
	}
	public void setAge(int age) {
		Age = age;
	}
	public String getAdrs() {
		return adrs;
	}
	public void setAdrs(String adrs) {
		this.adrs = adrs;
	}
	
	@Override
	public int compareTo(Users o) {
		// TODO Auto-generated method stub
		return 0;
	}
	
	

}
