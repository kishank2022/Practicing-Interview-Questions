package com.learning.interview.questions.java.questions;

public class Question1PrintNNaturalNo {

	// print N Natural No. without using any loop.
	public static void main_1(String[] args) {
		printNumber(1, 10);
	}
	public static void printNumber(int startingNumber, int endEnumber) {
		if(startingNumber<=endEnumber) {
			System.out.print(startingNumber+" ");
			printNumber(startingNumber+1, endEnumber);
		}
	}
//	static {
//		printNumber(20, 30);
//	}
	
	public static void main(String[] args) {
		StringBuilder sb = new StringBuilder();
		int endNumber=10;
		int startNumber = 1;
		buildNumber(sb, startNumber, endNumber);		
		System.out.println(sb.toString());
	}
	public static void buildNumber(StringBuilder sb, int currentNumber, int endNumber) {
		if(currentNumber>endNumber) {
			return;
		}
		sb.append(currentNumber);
		if(currentNumber<endNumber) {
			sb.append(" ");
		}
		buildNumber(sb, currentNumber + 1, endNumber);
	}
	
}
