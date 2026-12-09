package com.learning.interview.questions.java.questions.java8;

import java.util.Arrays;
import java.util.List;

import org.springframework.core.style.ToStringCreator;

public class ReduceMethodJava8 {
	/* Reduce Method in Streams.
	 in this reduce("", (String s1, String s2) "" - is the initial value of the O/P, 
	and S1 is the accumulated result till now and S2 is the iterated value
	*/
	public static void main_1(String[] args) {
		List<String> listOfString = Arrays.asList("Kishan", "Alok", "Mahesh", "Anita");
		String s3 = listOfString.stream().reduce("", (String s1, String s2)->{
			return s1.toUpperCase()+" "+s2.substring(2);
		});
		System.out.println("S3: "+s3);
	}
	
	// sum of all elements in list using .reduce() method- 
	public static void main_2(String[] args) {
		List<Integer> list1 = Arrays.asList(1,2,3,4,5);
		int sumOfElements = list1.stream().reduce(0, (n1, n2) -> {
			System.out.println("n1: "+n1);
			System.out.println("n2: "+n2);
			int sum = n1+n2;
			System.out.println("Sum till now: "+sum);
			return sum;
		});
	}
	
	// Input - "Kishan", "Alok", "Mahesh", "Anita";
//	Output - "KI", "AL", "MA", "AN";
	public static void main(String[] args) {
		List<String> list1 = Arrays.asList("Kishan", "Alok", "Mahesh", "Anita");
		String s1 = list1.stream().map(s -> s.toUpperCase().substring(0,2))
								  .filter(s -> !s.startsWith("A"))
								  .reduce("", ( s3, s4)->  s3+" "+s4).toString();
		System.out.println("String: "+s1);
	}
}
