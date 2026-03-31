package com.java8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class ComaparableExample implements Comparable<ComaparableExample>  {
	private String name;
	private String phone;
	int id;
	
	public ComaparableExample(String name, String phone, int id) {
		this.name=name;
		this.phone=phone;
		this.id=id;
		// TODO Auto-generated constructor stub
	}


	@Override
	public String toString() {
		return " [ " + name + ",  " + phone + ",  " + id + 
				 "]";
	}


	@Override
	public int compareTo(ComaparableExample ce){
		return this.id-ce.id;
		
	}
	
	

	public static void main(String[] args) {
		
		
		//use of comparabe is basis of object or multiple data lile A Student have  have may details Line roll number ,age name ,
		// when 
		// Comparable use for single comparision
		
		//if wewant  sinlge object  soritng then use sort() method
		
		ArrayList<ComaparableExample>list=new ArrayList<>();
		list.add(new ComaparableExample("Javed","123456",151));
		list.add(new ComaparableExample("Aliya","123457",112));
		list.add(new ComaparableExample("Sonu","123458",113));
		
		
		System.out.println(list);
		Collections.sort(list);
		
		System.out.println(list);

	}

}
