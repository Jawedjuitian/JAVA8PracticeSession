package com.java8;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class ConsumerDemo {
	
	 public static void main(String []args) {
		
		 //Now using  remover implemnetation of Consumer clas from top (implements Consumer<Integer>) and use lmbada
Consumer<Integer>con=t->System.out.println(" calling consumer and printing consumer  "+t);
con.accept(10);


//another example of consumer

	List <Integer>l=Arrays.asList(1,2,3);
	int count=0;
	l.stream().forEach(t ->System.out.println(+t+" "+" ")); //foreach method is Consumer FI return void
	l.stream().forEach(System.out::println);
	l.stream().forEach(con);
	

		 
	 
	 
	 
	 
	 }

}
