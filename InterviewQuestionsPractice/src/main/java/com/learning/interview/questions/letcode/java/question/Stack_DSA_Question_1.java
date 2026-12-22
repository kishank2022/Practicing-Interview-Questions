package com.learning.interview.questions.letcode.java.question;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.Stack;

/*
Q1. Build an Array With Stack Operations
Medium
Topics
premium lock icon
Companies
Hint
You are given an integer array target and an integer n.

You have an empty stack with the two following operations:

"Push": pushes an integer to the top of the stack.
"Pop": removes the integer on the top of the stack.
You also have a stream of the integers in the range [1, n].

Use the two stack operations to make the numbers in the stack (from the bottom to the top) equal to target. You should follow the following rules:

If the stream of the integers is not empty, pick the next integer from the stream and push it to the top of the stack.
If the stack is not empty, pop the integer at the top of the stack.
If, at any moment, the elements in the stack (from the bottom to the top) are equal to target, do not read new integers from the stream and do not do more operations on the stack.
Return the stack operations needed to build target following the mentioned rules. If there are multiple valid answers, return any of them.

 

Example 1:

Input: target = [1,3], n = 3
Output: ["Push","Push","Pop","Push"]
Explanation: Initially the stack s is empty. The last element is the top of the stack.
Read 1 from the stream and push it to the stack. s = [1].
Read 2 from the stream and push it to the stack. s = [1,2].
Pop the integer on the top of the stack. s = [1].
Read 3 from the stream and push it to the stack. s = [1,3].
Example 2:

Input: target = [1,2,3], n = 3
Output: ["Push","Push","Push"]
Explanation: Initially the stack s is empty. The last element is the top of the stack.
Read 1 from the stream and push it to the stack. s = [1].
Read 2 from the stream and push it to the stack. s = [1,2].
Read 3 from the stream and push it to the stack. s = [1,2,3].
Example 3:

Input: target = [1,2], n = 4
Output: ["Push","Push"]
Explanation: Initially the stack s is empty. The last element is the top of the stack.
Read 1 from the stream and push it to the stack. s = [1].
Read 2 from the stream and push it to the stack. s = [1,2].
Since the stack (from the bottom to the top) is equal to target, we stop the stack operations.
The answers that read integer 3 from the stream are not accepted.
 

Constraints:

1 <= target.length <= 100
1 <= n <= 100
1 <= target[i] <= n
target is strictly increasing.

class Solution {
    public List<String> buildArray(int[] target, int n) {
        
    }
}
*/
public class Stack_DSA_Question_1 {

	/**
	 * @param target
	 * @param n
	 * @return
	 */
	public static List<String> buildArray(int[] target, int n) {
        List<String> list1 = new ArrayList<>();
        int length_1 = target.length;
        System.out.println("length_1: "+length_1);
        int lastElement = target[length_1-1];
        System.out.println("lastElement: "+lastElement);
        Set<Integer> set1 = new HashSet<>();
        Stack<Integer> stack1 = new Stack<>();
        for(int i = 0; i<target.length; i++) {
        	set1.add(target[i]);
        }
        for(int i = 1; i<=lastElement; i++) {
        	if(set1.contains(i)) {
        		list1.add("Push");
        		stack1.push(i);
        	}else {
        		stack1.push(i);
        		list1.add("Push");
        		stack1.pop();
        		list1.add("Pop");
        	}
        } 
        for(String s : list1) {
        	System.out.println("S: "+s);
        }
        return list1;        
    }
	
	public static void main(String[] args) {
		int [] array1 = {1,2};
		buildArray(array1, 4);
	}
}
