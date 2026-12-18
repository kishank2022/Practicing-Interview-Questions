package com.learning.interview.questions.letcode.java.question;
/*
You have a set of integers s, which originally contains all the numbers from 1 to n. 
Unfortunately, due to some error, one of the numbers in s got duplicated to another number in the set, 
which results in repetition of one number and loss of another number.
You are given an integer array nums representing the data status of this set after the error.
Find the number that occurs twice and the number that is missing and return them in the form of an array.

Example 1:
Input: nums = [1,2,2,4]
Output: [2,3]

Example 2:
Input: nums = [1,1]
Output: [1,2]

Constraints:
2 <= nums.length <= 104
1 <= nums[i] <= 104
*/
public class SetMisMatchQ_1 {

	public static int[] findErrorNums(int[] nums) {

	    int n = nums.length;

	    int[] frequency = new int[n + 1];

	    int duplicate = 0;
	    int missing = 0;

	    // Count frequency of each number
	    for (int i = 0; i < n; i++) {
	        frequency[nums[i]]++;
	    }

	    // Find duplicate and missing numbers
	    for (int i = 1; i <= n; i++) {

	        if (frequency[i] == 2) {
	            duplicate = i;
	        }

	        if (frequency[i] == 0) {
	            missing = i;
	        }
	    }

	    return new int[]{duplicate, missing};
	}

	public static void main(String[] args) {
		int [] array1 = {3,2,2};
		int array2[] =  findErrorNums(array1);
		for(int i = 0; i<array2.length; i++) {
			System.out.println("element: "+array2[i]);
		}
	}
}
