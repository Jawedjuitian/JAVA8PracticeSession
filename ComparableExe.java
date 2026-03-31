package com.java8;

import java.util.ArrayList;
import java.util.Collections;

public class ComparableExe implements Comparable<ComparableExe> {
	private String name;
	private String phone;
	int id;
	@Override
	public int compareTo(ComparableExe o) {
		// TODO Auto-generated method stub
		return this.id-o.id;
	}

	
	
	@Override
	public String toString() {
		return "ComparableExe [name=" + name + ", phone=" + phone + ", id=" + id + ", getClass()=" + getClass()
				+ ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
	}



	public ComparableExe(String name, String phone, int id) {
		this.name=name;
		this.phone=phone;
		this.id=id;
	}
	
	

	public String getName() {
		return name;
	}




	public String getPhone() {
		return phone;
	}



	public int getId() {
		return id;
	}



	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList<ComparableExe>list=new ArrayList<>();
		list.add(new ComparableExe("Javed","123456",151));
		list.add(new ComparableExe("Aliya","123457",112));
		list.add(new ComparableExe("Sonu","123458",113));
		
		
		System.out.println("Unsorted  "+list);
		
		System.out.println("After sorted");
		
		Collections.sort(list);
		
		System.out.println(list);
	}


	
}
