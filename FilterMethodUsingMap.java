package com.java8;

import java.util.HashMap;
import java.util.Map;

public class FilterMethodUsingMap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Map<Integer,String>m=new HashMap();
		m.put(10, "rohan");
		m.put(14, "mohan");
		m.put(13, "sohan");
		m.put(11, "loah");
		m.put(18, "baman");
		m.put(16, "sman");
		
		// those key have even get value of those  form elelment
		
		m.entrySet().stream().filter(k->k.getKey()%2==0).forEach(k->System.out.println(k.getValue()));
		
		m.entrySet().stream().filter(k->k.getKey()%2!=0).forEach(System.out::print);

	}

}
