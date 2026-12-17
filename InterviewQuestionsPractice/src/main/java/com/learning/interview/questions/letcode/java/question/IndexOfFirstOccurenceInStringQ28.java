package com.learning.interview.questions.letcode.java.question;
/*
Given two strings needle and haystack, return the index of the first occurrence of needle in haystack, 
or -1 if needle is not part of haystack.
Example 1:
Input: haystack = "sadbutsad", needle = "sad"
Output: 0
Explanation: "sad" occurs at index 0 and 6.
The first occurrence is at index 0, so we return 0.
Example 2:
Input: haystack = "leetcode", needle = "leeto"
Output: -1
Explanation: "leeto" did not occur in "leetcode", so we return -1.
Constraints:
1 <= haystack.length, needle.length <= 104
haystack and needle consist of only lowercase English characters.
class Solution {   public int strStr(String haystack, String needle) {  } }
*/
public class IndexOfFirstOccurenceInStringQ28 {
	
	public static int strStr(String haystack, String needle) {
		int indexPosition = -1;
		try {
			String s2 = needle;
			String s1 = haystack;
			System.out.println("S1: "+s1+", S2: "+s2);
			for(int i = 0; i<=s1.length()-s2.length(); i++) {
				String s3 = "";
				System.out.println("S3 before: "+s3);
				System.out.println("i: "+ i+", i+s2.length: "+i+s2.length());
				s3 = s1.substring(i, i + s2.length());
				System.out.println("S3 after : "+s3);
				if(s3.equalsIgnoreCase(s2)) {
					indexPosition = i;
					break;
				}
			}
		}catch(Exception e) {
			e.printStackTrace();
			System.out.println(e.getMessage());
		}
		return indexPosition;
	}
	public static void main(String[] args) {
		int position = strStr("sadbutsad", "sad");
		System.out.println("position: "+position);
	}
}
