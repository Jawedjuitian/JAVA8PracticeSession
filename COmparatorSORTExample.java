package com.java8.database;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class COmparatorSORTExample {

	public static void main(String[] args) {
		
		// Now I am sort as basis on specific field like EMploye ID,EMployee Salary. that go for COmparator

	List<Employee>list=DataBaseLayer.getEmployeDetails();
	
	//Collections.sort(list, new MyComparator());
	
	// Using lambada expression
	
	Collections.sort(list, (o1,o2)->(int)(o1.getSalary()-o2.getSalary()));// this is another way of withous implementing Comparator interface and thier mehtods
	
	System.out.println(list);
	
	
	//Now using Stream API
	
	System.out.println("//Now using Stream API");
	
	list.stream().sorted((o1,o2)->(int) (o1.getSalary()-o2.getSalary())).forEach(System.out::println);
	
	// Now use Comparartormethod .comparing

	System.out.println("------------------------		// Now use Comparartor.comparing to sort based on sallary--------------------------------------------------");
	
	list.stream().sorted(Comparator.comparing(Employee::getSalary)).forEach(System.out::println);
	
	
	// now comapring based on name
	
	System.out.println("------------------------	// now comapring based on name--------------------------------------------------");

	
	list.stream().sorted(Comparator.comparing(Employee::getName)).forEach(System.out::println);
	
	//Now COmparing based on Dept
	
	System.out.println("------------------------//Now COmparing based on Dept  --------------------------------------------------");
	list.stream().sorted(Comparator.comparing(Employee::getDepartment)).forEach(System.out::println);
	
	}

}
/*
class MyComparator implements Comparator<Employee>{

	@Override
	public int compare(Employee o1, Employee o2) {
		
//		  return (int) (o1.getSalary()- o2.getSalary());// Assending order
		
		return (int) (o2.getSalary()-o1.getSalary());// Desending Order
	}
	

	
}
*/
