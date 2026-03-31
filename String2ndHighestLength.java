package com.example.demo.day1;

import java.util.Arrays;
import java.util.Comparator;

public class String2ndHighestLength  {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="I am learning stream API in java";
		// find 2nd highest lenght of String O/P-> stream
		String ans=Arrays.stream(s.split(" ")).sorted(Comparator.comparing(String::length).reversed()).
				skip(1).findFirst().get();
	
		
		MethodOvverride methodOvverride=new MethodOverrideImpl();
		methodOvverride.show();
	    System.out.println(methodOvverride.toString());
	}

}
