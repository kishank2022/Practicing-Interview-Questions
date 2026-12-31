package com.learning.interview.questions.letcode.java.question;

import java.util.Stack;

 public class MainClassCustomStack2 {
	Stack<Integer> stack1 = new Stack<>();
	public void push(int element1) {
		System.out.println("Element is going to push in Stack is : "+element1);
		stack1.push(element1);
		System.out.println("After Pushing the element the Stack is : "+stack1);
	}
	
	public int pop() {
		int element1 = -1;
		if(!stack1.isEmpty()) {
			element1 = Integer.valueOf(stack1.pop());
		}
		System.out.println("Pop element: "+element1);
		return element1;
	}
	
	public int top() {
		int element1 = 0;
		if(!stack1.isEmpty()) {
			element1 = Integer.valueOf(stack1.peek());
		}
		System.out.println("Peek element: "+element1);
		return element1;
	}
	
	public int getMin() {
		int minimumELement = 0;
		if(!stack1.isEmpty()) {
			minimumELement = stack1.peek();
		}
		while(!stack1.isEmpty()) {
			int element1 = stack1.pop();
			if(element1<minimumELement) {
				minimumELement = element1;
			}
		}
		System.out.println("minimumELement: "+minimumELement);
		return minimumELement;
	}	
	
		public static void main(String[] args) {
			MainClassCustomStack2 customStack = new MainClassCustomStack2();
			customStack.push(5);
			customStack.push(3);
			customStack.push(7);
			System.out.println(customStack.getMin());
		}
	
}


