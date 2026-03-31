package com.java8;

import java.util.Arrays;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;


public class FiletrMethod1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	        List<String> items = Arrays.asList("apple", "banana", "cherry");
	        List<String> item=   items.stream()
            .filter(i -> i.startsWith("a")).collect(Collectors.toList());
	        System.out.println(item);
           
		    
	
	//by using foreach method
	
	     items.stream().filter(it->it.startsWith("b")).forEach(it->System.out.println(it));
	     
	     // by using method reference
	     
	     	items.stream().filter(i->i.startsWith("c")).forEach(System.out::println);
	     	
	
	}

}
