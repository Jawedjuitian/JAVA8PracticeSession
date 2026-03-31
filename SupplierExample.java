package com.java8;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class SupplierExample /* implements Supplier<String> */
{
	/*
	 * @Override public String get() { return "hi Javed "; }
	 */

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	//	Supplier <String>st=new SupplierExample();
		//System.out.println(st.get());
		//Now using  remover implemnetation of Consumer clas from top (implements Consumer<Integer>) and use lmbada
		
		Supplier <String>st=()//it method has no argument that why we gave only empty parenthesis
				->{
			return "Hi Javed";
				};
				
				//System.out.println(st.get());
		
				
				List<String> l = Arrays.asList(/* "a","b" */);
				// if find any thing from list return other wise return Hi Javed From Supplier
				System.out.println(l.stream().findAny().orElseGet(st));//oeElseGet is Supplier method
				
	}

}
