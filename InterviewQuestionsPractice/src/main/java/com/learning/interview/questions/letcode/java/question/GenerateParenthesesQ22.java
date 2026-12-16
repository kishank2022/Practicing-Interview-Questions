package com.learning.interview.questions.letcode.java.question;

import java.util.ArrayList;
import java.util.List;

/*
Given n pairs of parentheses, write a function to generate all combinations of well-formed parentheses.
Example 1:
Input: n = 3
Output: ["((()))","(()())","(())()","()(())","()()()"]
Example 2:
Input: n = 1
Output: ["()"]
Constraints:
1 <= n <= 8
class Solution {   public List<String> generateParenthesis(int n) { } }
*/
public class GenerateParenthesesQ22 {
	
	public static void main(String[] args) {

        int n = 3;

        GenerateParenthesesQ22 obj = new GenerateParenthesesQ22();

        List<String> result = obj.generateParenthesis(n);

        System.out.println("Input n: " + n);
        System.out.println("Valid Parentheses:");

        result.forEach(System.out::println);
    }

	public List<String> generateParenthesis(int n) {
		List<String> list1 = new ArrayList<>();
		System.out.println("Input n: "+n);
		backtrack(list1, new StringBuilder(), 0, 0, n);
		return list1;
		
	}
	
	public void backtrack(List<String> list1, StringBuilder current, int open, int close, int n ) {
		if(current.length() == 2*n) {
			list1.add(current.toString());
			return;
		}
		if(open<n) {
			current.append('(');
			backtrack(list1, current, open+1, close, n);
			current.deleteCharAt(current.length()-1);
		}
		if(close<open) {
			current.append(')');
			backtrack(list1, current, open, close+1, n);
			current.deleteCharAt(current.length() - 1);
		}
	}
}
