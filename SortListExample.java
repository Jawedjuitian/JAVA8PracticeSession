package com.java8.database;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SortListExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> list=new ArrayList<>();

		list.add(10);
		list.add(100);
		list.add(104);
		list.add(105);
		list.add(90);
		list.add(1055);
		list.add(1045);
		list.add(1045);
		System.out.println(list);
		Collections.sort(list);
		System.out.println(list);
		list.stream().sorted().forEach(l->System.out.println(l));//assending order
		
		list.stream().sorted(Comparator.reverseOrder()).forEach(r->System.out.println(r));// Desending Order
		
		
		

	}

}
