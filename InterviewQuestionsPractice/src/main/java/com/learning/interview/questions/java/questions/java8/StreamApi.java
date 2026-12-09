package com.learning.interview.questions.java.questions.java8;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

class Employee{
	private String name;
	private List<Number> numbers;
	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Employee(String name, List<Number> numbers) {
		super();
		this.name = name;
		this.numbers = numbers;
	}
	@Override
	public String toString() {
		return "Employee [name=" + name + ", numbers=" + numbers + "]";
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public List<Number> getNumbers() {
		return numbers;
	}
	public void setNumbers(List<Number> numbers) {
		this.numbers = numbers;
	}
	
	
}

class Number{
	private String number1;

	public Number() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Number(String number1) {
		super();
		this.number1 = number1;
	}

	@Override
	public String toString() {
		return "Number [number1=" + number1 + "]";
	}

	public String getNumber1() {
		return number1;
	}

	public void setNumber1(String number1) {
		this.number1 = number1;
	}
	
}

public class StreamApi {

	public static void main_1(String[] args) {
		List<String> list1 = Arrays.asList("Kishan", "Mahesh", "Alok", "Anita");
		List<String> list2 = list1.stream()
				.filter(s -> s.startsWith("A"))
				.map(s -> s.toUpperCase().substring(0, 3))
				.collect(Collectors.toList()); 
		for(String s: list2) {
			System.out.println("s: "+s);
		}
	}
	
	// use of map and flatmap 
	public static void main_2(String[] args) {
		Number num1 = new Number("123");
		Number num2 = new Number("456");
		Number num3 = new Number("789");
		
		Employee emp1 = new Employee("emp1", Arrays.asList(num1, num2));
		Employee emp2 = new Employee("emp2", Arrays.asList(num3));
		List<Employee> empList = Arrays.asList(emp1, emp2);
		List<String> empNames = empList.stream()
				.filter(emp -> emp.getName().endsWith("1"))
				.map(s -> s.getName().toUpperCase())
				.collect(Collectors.toList());
		for(String name: empNames) {
			System.out.println("name: "+name);
		}
		List<Number> mobileNumbers = empList.stream()
				.filter(s -> s.getName().endsWith("1"))
				.flatMap(emp -> emp.getNumbers().stream()
						//.filter(num -> num.getNumber1().endsWith("3"))
						)
				.collect(Collectors.toList());
		for(Number n : mobileNumbers) {
			System.out.println(n.getNumber1());
		}
	}
	
	// use of sorted in Streams
	public static void main(String[] args) {
		List<Integer> list1 = Arrays.asList(1,2,1,6,7,2,8,9,2,3,3,10);
		List<Integer> list2 = list1.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
		List<Integer> list3 = list2.stream().sorted().collect(Collectors.toList());
		List<Integer> list4 = list1.stream().distinct().collect(Collectors.toList());
		List<Integer> list5 = list1.stream().distinct().limit(2).collect(Collectors.toList());
		List<Integer> list6 = list1.stream().distinct().skip(3).collect(Collectors.toList());
		for(Integer i : list2) {
		//	System.out.println("i: "+i);
		}
		for(Integer i : list3) {
			// System.out.println("i: "+i);
		}		
		for(Integer i : list6) {
			 //System.out.println("i: "+i);
		}
		list6.forEach(c -> {
//			System.out.println("c: "+c);
		});
		int sum_1 = list6.stream().reduce(0, (n1, n2) -> {
			int sum1 = n1+n2;
			return sum1;
		});
		//System.out.println("sum_1: "+sum_1);
		long numberOfElements = list6.stream().count();
		System.out.println("numberOfElements: "+numberOfElements);
		
		Optional<Integer> opt1 = list6.stream().filter(n -> n>8).findFirst();
		System.out.println("OPT1: "+opt1.get());
	}
}
