package com.java8.database;

import java.util.List;
import java.util.stream.Collectors;

public class TaxPayerServices {
	public static List<Employee> getTaxPayeName(){
		List<Employee>list=DataBaseLayer.getEmployeDetails().stream().filter(sal->sal.getSalary()>500000).collect(Collectors.toList());
		return list; 
		
		
		// try another way by forEach() and Method Reference but foreach method does not return anything
		
	// return (DataBaseLayer.getEmployeDetails().stream().filter(sal->sal.getSalary()>=500000)).forEach(System.out::println);
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println(getTaxPayeName());

	}

}
