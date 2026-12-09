package com.learning.interview.questions.java.questions.java8;

public class SumInterfaceImpl {
	public static void main_1(String[] args) {
//		SumInterface sum1 = (n1, n2) -> {
//			System.out.println("Impl sum: " + (n1 + n2));
//		};
//		sum1.sum(10, 20);
//		sum1.defaultSum(10,20);
	}
	// Predicate Example
	/* public static void main(String[] args) {
		SumInterface sum = (n1, n2) -> {
			return n1>n2;
		};
		boolean ans = sum.predicateMethod(10, 20);
		System.out.println(ans);
		boolean ans_1 = sum.predicateMethod(100, 20);
		System.out.println(ans_1);
	} */
	public static void main(String[] args) {
		SumInterface example = (n1, n2) -> {
			return n1*n2;
		};
		System.out.println("Product: "+example.functionMethod(10, 2));
	}
	
}
