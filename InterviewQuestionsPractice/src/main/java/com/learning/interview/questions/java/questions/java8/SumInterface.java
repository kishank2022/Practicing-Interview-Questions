package com.learning.interview.questions.java.questions.java8;

@FunctionalInterface
public interface SumInterface {
	//public void sum(int n1, int n2);	
	//public boolean predicateMethod(int n1, int n2);
	public int functionMethod(int n1, int n2);
	public static void staticSum(int n1, int n2) {
		System.out.println("Static sum of "+n1+" & "+n2+" is "+(n1+n2));
	}	
	default void defaultSum(int n1, int n2) {
		System.out.println("Default sum of "+n1+" & "+n2+" is "+(n1+n2));
	}
}
