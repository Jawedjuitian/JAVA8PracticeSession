package com.java8;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Filter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	/*
	 	
	
		ArrayList<Integer> list=new ArrayList<Integer>();
		list.add(2);
		list.add(3);
		list.add(4);
		list.add(5);
		list.add(6);
		
		*/
		
		
		//without using add method we can directly
		// create Arraylist COllection using Arrays.asList()
		
		
		List<Integer>arrlist= Arrays.asList(2,3,4,5,6,7,8,15,32,43,44,24,32,33,22,55,5,8,6,15,42);
		//now filter the data and store in new list
		
		
		//		//Even find from List

		List<Integer> evenlist=new ArrayList<Integer>();
		evenlist=arrlist.stream().filter(n->n%2==0).collect(Collectors.toList());
		
		System.out.println("Even Number :");
		System.out.println(evenlist);
		
		
		//Odd find from List

		System.out.println("Odd Number :");
		
		List<Integer> oddlist=new ArrayList<Integer>();
		oddlist=arrlist.stream().filter((n)->n%2!=0).collect(Collectors.toList());
		System.out.println(oddlist);
		

		//remove numbe which is less than 10 and ;
		
		List<Integer> greaterList=new ArrayList<Integer>();
		greaterList=arrlist.stream().filter((n)->n>=10&&n%2==0).collect(Collectors.toList());
		System.out.println("Number is greater than 10 and also that number is EVEN ");
		System.out.println(greaterList);
		
		
		// sort the character on the basis of length
		
		List<String>chrlist= Arrays.asList("aliya","sonu","boss","stalin","mike");
		
		List<String>lengthList=new ArrayList<String>();
		
		List<String> s=(List<String>) chrlist.stream().sorted().collect(Collectors.toList());
		System.out.println(s);
		
		

		

	}

}
