package com.learning.interview.questions.letcode.java.question;

import java.util.Stack;

import javax.xml.stream.events.Characters;

public class StackProblemsConcepts {

	// Example 1: Reverse a String Using Stack
	public static void main_1(String[] args) {
		String s = "Kishan";
		Stack<Object> stack1 = new Stack<>();
		char[] array1 = s.toCharArray();
		for (int i = 0; i < array1.length; i++) {
			stack1.push(array1[i]);
		}
		String s2 = new String();
		while (!stack1.empty()) {
			s2 = s2 + String.valueOf(stack1.pop());
		}
		System.out.println("s2: " + s2.toString());
	}

	public static boolean validParentheses(String s) {
		String s1 = s; // s = "()[]{}"
		Stack<Character> stack1 = new Stack<>();
		for (char c1 : s1.toCharArray()) {
			System.out.println("c1: " + c1);
			System.out.println(stack1);
			if ('(' == c1 || '[' == c1 || '{' == c1) {
				stack1.push(c1);
			} else {
				if (stack1.isEmpty()) {
					return false;
				}
				if (')' == c1) {
					char c2 = stack1.peek();
					if (c2 != '(') {
						return false;
					} else {
						stack1.pop();
					}
				} else if (']' == c1) {
					char c2 = stack1.peek();
					if (c2 != '[') {
						return false;
					} else {
						stack1.pop();
					}
				} else if ('}' == c1) {
					char c2 = stack1.peek();
					if (c2 != '{') {
						return false;
					} else {
						stack1.pop();
					}
				}
			}
		}
		return stack1.isEmpty();

	}

	// Example 2: Valid Parentheses
	public static void main_2(String[] args) {
		String s1 = "()[{}";
		System.out.println(validParentheses(s1));
	}

	// Example 3: Remove Adjacent Duplicates in String //input = abbaca, output = ca
	public static String removeAdjacentDuplicate(String s) {
		String s1 = "";
		Stack<Character> stack1 = new Stack<>();
		for (char c1 : s.toCharArray()) {
			System.out.println(stack1);
			System.out.println(stack1.isEmpty());
			if (stack1.isEmpty()) {
				stack1.push(c1);
			} else {
				char c2 = stack1.peek();
				System.out.println("c2: " + c2);
				if (c1 == c2) {
					stack1.pop();
				} else {
					stack1.push(c1);
				}
			}
		}
		while (!stack1.isEmpty()) {
			s1 = String.valueOf(stack1.pop()) + s1;
		}
		System.out.println("s1: " + s1);
		return s1;
	}

	public static void main_3(String[] args) {
		removeAdjacentDuplicate("abbaca");
	}

	public static int[] nextGreater(int[] nums) { // Input - nums = [4, 5, 2, 10]
		int n = nums.length;
		int[] result = new int[n]; // 5,10,10,-1
		Stack<Integer> stack = new Stack<>(); // 4,5,10
		for (int i = n - 1; i >= 0; i--) {
			while (!stack.empty() && stack.peek() <= nums[i]) {
				stack.pop();
			}
			if (stack.empty()) {
				result[i] = -1;
			} else {
				result[i] = stack.peek();
			}
			stack.push(nums[i]);
		}
		return result;
	}

	// Example 4: Next Greater Element, Problem: Given an array, find the next
	// greater element for every element. // Input - nums = [4, 5, 2, 10], Output =
	// [5, 10, 10, -1],
	public static void main_4(String[] args) {

	}

//	Example 6: Evaluate Postfix Expression Input = "23+5*" (2 + 3 = 5 5 * 5 = 25) = output = 25
	public static int postFixExp(String s1) {
		System.out.println("Input: " + s1);
		Stack<Integer> stack1 = new Stack<>();
		Stack<Character> stack2 = new Stack<>();
		for (char c1 : s1.toCharArray()) {
			System.out.println("Character c1: " + c1);
			if (c1 == '1' || c1 == '2' || c1 == '3' || c1 == '4' || c1 == '5' || c1 == '6' || c1 == '7' || c1 == '8'
					|| c1 == '9' || c1 == '0') {
				stack1.push(Integer.valueOf(String.valueOf(c1)));
			} else if (c1 == '+' || c1 == '-' || c1 == '*' || c1 == '/' || c1 == '%') {
				stack2.push(c1);
			}
			if (!stack2.isEmpty() && stack1.size() >= 2) {
				int element1 = stack1.pop();
				int element2 = stack1.pop();
				int operation1 = stack2.pop();
				if ('+' == operation1) {
					int result = element2 + element1;
					stack1.push(result);
				} else if ('-' == operation1) {
					int result = element2 - element1;
					stack1.push(result);
				} else if ('*' == operation1) {
					int result = element2 * element1;
					stack1.push(result);
				} else if ('/' == operation1) {
					int result = element2 / element1;
					stack1.push(result);
				} else if ('%' == operation1) {
					int result = element2 % element1;
					stack1.push(result);
				}
			}
		}
		if (!stack1.isEmpty()) {
			System.out.println("Stack1: " + stack1);
		}
		return stack1.peek();
	}

	public static void main_6(String[] args) {
		postFixExp("23+5*");
	}

	// Example 7: Stock Span Problem, Problem: Given stock prices for different
	// days, find the stock span for every day.
	// Stock span means the number of consecutive days, including the current day,
	// for which the stock price was less than or equal to the current day's price.
	// I/P = prices = [100, 80, 60, 70, 60, 75, 85], O/P = [1, 1, 1, 2, 1, 4, 6]
	public static int[] stockSpan(int[] prices) {
	    int n = prices.length;
	    int[] span = new int[n];
	    Stack<Integer> stack = new Stack<>();
	    for (int i = 0; i < n; i++) {
	        while (!stack.isEmpty() && prices[stack.peek()] <= prices[i]) {
	            stack.pop();
	        }
	        if (stack.isEmpty()) {
	            span[i] = i + 1;
	        } else {
	            span[i] = i - stack.peek();
	        }
	        stack.push(i);
	    }

	    return span;
	}

}
