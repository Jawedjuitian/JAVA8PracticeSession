package com.java8;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class PredicateExample /* implements Predicate<Integer > */ {
	 
	/*public boolean test(Integer i) {
	 		if(i%2==0) 
	 			return true;
	 		
	 		else
	 			return false;
		
	}*/

	public static void main(String[] args) {
	 		
		//Predicate<Integer>prdt=new PredicateExample();
	//	System.out.println(prdt.test(10));
		
		
		//now use lambda
		Predicate<Integer> prdt=i->(i%2==0);
		System.out.println(prdt.test(5));
		
		
		
		//now usinfg Stream 
		
		//use filter() -> it is also the filert the stream of data 
		
		List <Integer>l=Arrays.asList(1,2,3,4,5,6,7,8,9);
		l.stream().filter(prdt).forEach(i->System.out.println("  Even "+i));;
	

	}

}
