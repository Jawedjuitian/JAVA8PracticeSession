package com.java8;

import java.util.ArrayList;
import java.util.List;

public class StreamAPIExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String> list=new ArrayList();
		list.add("aa6");
		list.add("bb5");
		list.add("cc3");
		list.add("ddd7");
		list.add("eee8");
		for(String s:list) {
			//System.out.println(s);
		}
		//now use stream
		list.stream().map(l->l.charAt(2)).forEach(System.out::print);

	}

}
