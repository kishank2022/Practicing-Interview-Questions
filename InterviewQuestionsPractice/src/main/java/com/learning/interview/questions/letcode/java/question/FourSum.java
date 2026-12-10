package com.learning.interview.questions.letcode.java.question;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
Given an array nums of n integers, return an array of all the unique quadruplets [nums[a], nums[b], nums[c], nums[d]] such that:
0 <= a, b, c, d < n
a, b, c, and d are distinct.
nums[a] + nums[b] + nums[c] + nums[d] == target
You may return the answer in any order.
Example 1:
Input: nums = [1,0,-1,0,-2,2], target = 0
Output: [[-2,-1,1,2],[-2,0,0,2],[-1,0,0,1]]
Example 2:
Input: nums = [2,2,2,2,2], target = 8
Output: [[2,2,2,2]]
Constraints:
1 <= nums.length <= 200
-109 <= nums[i] <= 109
-109 <= target <= 109
*/



public class FourSum {

    public static List<List<Integer>> fourSum(int[] nums, int target) {

        List<List<Integer>> result = new ArrayList<>();

        // Step 1: Sort the array
        Arrays.sort(nums);

        // Step 2: First element
        for (int i = 0; i < nums.length - 3; i++) {

            // Skip duplicate values
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            // Step 3: Second element
            for (int j = i + 1; j < nums.length - 2; j++) {

                if (j > i + 1 && nums[j] == nums[j - 1]) {
                    continue;
                }

                // Step 4: Third element
                for (int k = j + 1; k < nums.length - 1; k++) {

                    if (k > j + 1 && nums[k] == nums[k - 1]) {
                        continue;
                    }

                    // Step 5: Fourth element
                    for (int l = k + 1; l < nums.length; l++) {

                        if (l > k + 1 && nums[l] == nums[l - 1]) {
                            continue;
                        }

                        // Calculate sum
                        long sum = (long) nums[i] + nums[j]
                                            + nums[k] + nums[l];

                        if (sum == target) {

                            List<Integer> temp = Arrays.asList(
                                nums[i], nums[j], nums[k], nums[l]
                            );

                            result.add(temp);
                        }
                    }
                }
            }
        }

        return result;
    }

    public static void main(String[] args) {

        int[] array1 = {1, 0, -1, 0, -2, 2};

        int target = 0;

        List<List<Integer>> list2 = fourSum(array1, target);

        System.out.println("List2: " + list2);
    }
}
