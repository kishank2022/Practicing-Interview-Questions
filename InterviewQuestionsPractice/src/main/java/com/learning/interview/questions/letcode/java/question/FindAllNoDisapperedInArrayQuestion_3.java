package com.learning.interview.questions.letcode.java.question;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/*
Given an array nums of n integers where nums[i] is in the range [1, n], 
return an array of all the integers in the range [1, n] that do not appear in nums.

Example 1:
Input: nums = [4,3,2,7,8,2,3,1]
Output: [5,6]

Example 2:
Input: nums = [1,1]
Output: [2]

Constraints:
n == nums.length
1 <= n <= 105
1 <= nums[i] <= n

public List<Integer> findDisappearedNumbers(int[] nums) {
        
    }
*/
public class FindAllNoDisapperedInArrayQuestion_3 {

	public static void main(String[] args) {
		int [] array1 = {4,3,2,7,8,2,3,1};
		findDisappearedNumbers(array1);
	}
	
	public static List<Integer> findDisappearedNumbers(int[] nums) {
        int n = nums.length;
        System.out.println("Length of array: "+n);
        Set<Integer> set1 = new HashSet<>();
        for(int i = 0; i<nums.length; i++) {
        	set1.add(nums[i]);
        }
        int n2 = set1.size();
        System.out.println("Size of set: "+n2);
        int n3 = n - n2;
        System.out.println("Differenece: "+n3);
        List<Integer> list1 = new ArrayList<>();
        int j = 0;
        for(int i = 1; i<=nums.length; i++) {
        	int element = i;
        	if(!set1.contains(element)) {
        		list1.add(element);
        	}
        }
        for(int i = 0; i<list1.size(); i++) {
        	System.out.println("element: "+list1.get(i));
        }
        return list1;
    }
	
	
}
