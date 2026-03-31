package com.example.demo.day1;

public class Day1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Day 1 String Basic (Pattern Practice)
		//Q1 Count Vowels;
		//hello ->op : 2
		
		String s="hello";
		long count= s.chars().
				filter(c->"aeiou".indexOf(c)!=-1)
				.count();
				
           System.out.println(count);
           
           
         //Q1 Count Consonent;
           
           String con="hi Javed";
   		long consCount= con.replace(" ", "").toLowerCase().chars().
   				filter(c->"aeiou".indexOf(c)==-1)
   				.count();
   				
              System.out.println(consCount);
              
              // Q2 Count UpparCase
              
              String s3="HeLLo";
              long countCase=s3.chars().filter(c->Character.isUpperCase(c)).count();
              
              //Q4 Count Letter Character
              String s4="a@b$1$";
              long letterCOunt=s4.chars().filter(c->Character.isAlphabetic(c)).count();
              
              
           //   Q5 count special character
              
              String s5="ABD@!1234GH#";
              long countSpeacial=s5.chars().filter(c->!Character.isLetterOrDigit(c)).count();
              
	}

}
