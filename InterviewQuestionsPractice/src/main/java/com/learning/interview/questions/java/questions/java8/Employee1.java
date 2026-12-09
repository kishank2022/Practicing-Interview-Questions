package com.learning.interview.questions.java.questions.java8;

public class Employee1 {

	public String name;
	public int age;
	public Employee1() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Employee1(String name, int age) {
		super();
		this.name = name;
		this.age = age;
	}
	@Override
	public String toString() {
		return "Employee1 [name=" + name + ", age=" + age + "]";
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	
	
}
