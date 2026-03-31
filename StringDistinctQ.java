package com.example.demo.day1;

import java.util.Arrays;

public class StringDistinctQ {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="dadcadef";
		
		Arrays.stream(s.split("")).
		distinct().
		forEach(System.out::print);

	}

}
