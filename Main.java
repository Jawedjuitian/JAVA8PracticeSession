package com.usersortbyage;

import java.util.ArrayList;
import java.util.List;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Users>list=new ArrayList<Users>();
		list.add(new Users("Mohan",18,"Delhi"));
		list.add(new Users("Rohan",30,"Kol"));
		list.add(new Users("Sohan",39,"Mumbai"));
		list.add(new Users("Johan",25,"Bnglr"));
		list.add(new Users("Nohan",27,"Punjab"));
		
		
		
		//list.stream().sorted((o1,o2)->(o1.getAge()-o2.getAge())).forEach(System.out::println);
		
	}

}
