package com.learning.interview.questions.java.questions.java8;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Question1 {

	public static void main_1(String[] args) {
		int [] array1 = {1,2,33,3,4,5,6,2,7,8,9,10,11,66};
		long evenElementsCount = Arrays.stream(array1).filter(n -> n%2 == 0).count();
		long oddElementsCount = Arrays.stream(array1).filter(n -> n%2 != 0).count();
		System.out.println("evenElementsCount: "+evenElementsCount);
		System.out.println("oddElementsCount: "+oddElementsCount);
		Set<Integer> set1 = new HashSet<>();
//		Optional<Integer> opt1 = Arrays.stream(array1).boxed().filter(n -> !set1.add(n)).findFirst();
//		System.out.println("first Duplicate: "+opt1.get());
//		Optional<Integer> opt2 = Arrays.stream(array1).boxed().filter(n -> !set1.add(n)).skip(1).findFirst();
//		System.out.println("second Duplicate: "+opt2.get());
		Optional<Integer> opt3 = Arrays.stream(array1).boxed().distinct().sorted(Comparator.reverseOrder()).findFirst();
		System.out.println("Maximum element: "+opt3.get());
		Optional<Integer> opt4 = Arrays.stream(array1).boxed().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst();
		System.out.println("Second max element: "+opt4.get());		
		Optional<Integer> opt5 = Arrays.stream(array1).boxed().distinct().sorted().findFirst();
		Optional<Integer> opt6 = Arrays.stream(array1).boxed().distinct().sorted().skip(1).findFirst();
		System.out.println("MinElement: "+opt5.get()+" | SecondMinElement: "+opt6.get());
	}
	
	public static void main_2(String[] args) {
		Employee1 emp1 = new Employee1("kishan1", 1);
		Employee1 emp2 = new Employee1("kishan2", 2);
		Employee1 emp3 = new Employee1("kishan3", 3);
		Employee1 emp4 = new Employee1("kishan4", 4);
		Employee1 emp5 = new Employee1("kishan5", 5);
		Employee1 emp6 = new Employee1("kishan6", 3);
		Employee1 emp7 = new Employee1("kishan7", 4);
		Employee1 emp8 = new Employee1("kishan8", 4);
		List<Employee1> list1 = Arrays.asList(emp1, emp2, emp3, emp4, emp5, emp6, emp7, emp8);
		// Employee with highest salary
		Optional<Integer> opt1 = list1.stream()
				.map(emp -> emp.getAge())
				.distinct()
				.sorted(Comparator.reverseOrder())
				.findFirst();
		System.out.println("Highest Salary: "+opt1.get());
		Optional<Integer> opt2 = list1.stream()
				.map(emp -> emp.getAge())
				.distinct()
				.sorted(Comparator.reverseOrder())
				.skip(1)
				.findFirst();
		System.out.println("Second Highest Salary: "+opt2.get());
		Optional<Integer> opt3 = list1.stream()
				.map(emp -> emp.getAge())
				.distinct()
				.sorted()
				.findFirst();
		System.out.println("Lowest Age: "+opt3.get());
	}
	
	public static void main_4(String[] args) {
		String s1 = "maharashtra";
		Map<Character, Long> map1 = s1.chars()
				.mapToObj(c -> (char) c)
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		System.out.println("map1: "+map1);
		Set<Character> set1 = new HashSet<>();
		Set<Character> set2 = new HashSet<>();
//		char c1 = s1.chars()
//			.mapToObj(c -> (char) c)
//			.filter(c -> !set1.add(c)).findFirst().get();
//		System.out.println("First Repeating character: "+c1);
		s1.chars()
			.mapToObj(c -> (char) c)
			.forEach(c -> {
				if(!set1.add(c)) {
					set2.add(c);
					}
				});
		char c1 = s1.chars()
			.mapToObj(c -> (char) c)
			.filter(c -> !set2.contains(c))
			.findFirst()
			.get();
		System.out.println("First non repeating character: "+c1);
	}
	public static void main_5(String[] args) {
		String s1 = "Hi I am Kishan";
		String [] array1 = s1.split(" ");
		String s2 = Arrays.stream(array1).reduce("", (String s3, String s4) -> {
			return s4 + " "+ s3;
		});
		System.out.println("s1: "+s1);
		System.out.println("s2: "+s2);
	}
	
	public static void main_6(String[] args) {
		List<String> list1 = Arrays.asList("kisHAn", "", "aaloK", "", null);
		List<String> list2 = list1.stream()
								.filter(s -> s!=null && !"".equalsIgnoreCase(s) && !s.isEmpty())
								.map( s -> {
									String s1 = s.substring(0,2).toUpperCase();
									String s2 = s.substring(2,s.length()).toLowerCase();
									return s1+s2;
								}).collect(Collectors.toList());
		list2.forEach(s -> {
			long count1 = s.chars()
						.mapToObj(c -> (char) c)
						.filter(c -> c == 'a' || c == 'A')
						.count();
			System.out.println("count1: "+count1);
		});
		System.out.println("list2: "+list2);
	}
	public static void main_7(String[] args) {
		List<String> list1 = Arrays.asList("Kishan", "Alok", "mahesh", "anita");
		List<String> list2 = list1.stream().map(s -> {
			s = s.replace('n', '?'); s = s.replace('N', '?'); s = s.replace('m', '?'); s = s.replace('M', '?');
			return s;
		}).collect(Collectors.toList());
		System.out.println("list2:"+list2);
	}
	// Duplicate String element 
	public static void main_8(String[] args) {
		List<String> names = Arrays.asList("Kishan", "Alok", "Mahesh", "Kishan", "Anita", "Alok");
		List<String> duplicateNames = 
			names.stream()
			.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
			.entrySet()
			.stream()
			.filter(element -> element.getValue()>1)
			.map(Map.Entry::getKey)
			.collect(Collectors.toList());
			System.out.println("Duplicate names : "+duplicateNames);
	}
	// prime numbers from list of integers 
	public static boolean testPrime(int n) {
		int count = 0;
		for(int i = 1; i<=n; i++) {
			if(n%i == 0) {
				count = count + 1;
			}
		}
		if(count <= 2) {
			return true;
		}
		return false;
	}
	public static void main_9(String[] args) {
		List<Integer> list1 = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
		List<Integer> list2 = list1.stream().filter(Question1::testPrime).collect(Collectors.toList());
		System.out.println("Prime elements: "+list2);
	}
	
	// Palindrome
	public static void main(String[] args) {
		String s1 = "level"; 
		char[] array1 = s1.toCharArray();
		int left = 0; int right = s1.length()-1;
		while(left<right) {
			if(array1[left]!=array1[right]) {
				System.out.println("Not a Palindrome!!");
				System.exit(0);
			}
			left = left + 1; right = right -1;
		}
		System.out.println("String is Palindrome!");
	}
}
