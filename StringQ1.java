package com.example.demo.day1;

import java.util.Arrays;
import java.util.Comparator;

public class StringQ1 {

	public static void main(String[] args) {
		String s="I am learning stream API in java";
		// o/p=learning i.e highest lenfth;
		
		String ans=Arrays.stream(s.split(" ")).
				max(Comparator.comparing(String::length)).get();
		System.out.print(ans);

	}

}
