package com.java8;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CalAvgInt {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> list=Arrays.asList(1,2,3,4,5,6);
		double avgList=list.stream().mapToInt(Integer::intValue).average().orElse(0.0);
		System.out.println(avgList);

	}
}
