package com.java8.database;

import java.util.ArrayList;
import java.util.List;

public class DataBaseLayer {
	public static List<Employee>getEmployeDetails(){
	 List<Employee>list=new ArrayList<>();

	list.add(new Employee(141,"Alfaaz","Enginering",800000));
	list.add(new Employee(121,"Sabbab","Deploymnet",400000));
	list.add(new Employee(131,"Gulzar","Devops",500000));
	list.add(new Employee(151,"Murshad","SOftwareTesting",300000));
	list.add(new Employee(111,"Gurbat","Artificial",1000000));
	list.add(new Employee(161,"Ghalib","Machine Learning",1500000));
	

	return list;



	}

}
