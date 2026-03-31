package com.java8;

import java.util.List;
import java.util.stream.Collectors;

public class TaxServiceDBTASK {
	public static List<Employee>evaluateTaxUser(){
		return DataBaseExampleUsingJava8.getEmployee().stream().filter(s->s.getSalary()>=500000).collect(Collectors.toList());
		
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(evaluateTaxUser());
		

	}

}
