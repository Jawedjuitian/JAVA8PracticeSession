package com.example.demo.day1;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.scheduling.annotation.Async;



public class Day2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		//Merge  twoList with uniqdata
		List<Integer>list=Arrays.asList(1,2,3,2);
		List<Integer>list2=Arrays.asList(4,5,6,7);
		
		List<Integer>UniquList=Stream.concat(list.stream(),list2.stream())
				.distinct().collect(Collectors.toList());
		
		System.out.println(UniquList);
		
		
		// Merge list alldata also duplicate
		List<Integer>mergerList=Stream.concat(list.stream(), list2.stream()).collect(Collectors.toList());
		
		System.out.println(mergerList);
		
		// Find duplicate element in List
		
		Set<Integer>seen=new HashSet<>();
		
		Set<Integer>duplicateData=list.stream().filter(n->!seen.add(n)).collect(Collectors.toSet());
		System.out.println(duplicateData);

	}

}
