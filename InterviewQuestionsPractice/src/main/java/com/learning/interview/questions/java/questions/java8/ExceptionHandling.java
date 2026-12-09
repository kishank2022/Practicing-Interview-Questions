package com.learning.interview.questions.java.questions.java8;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.sql.Connection;

public class ExceptionHandling {

	public static void main(String[] args) throws FileNotFoundException, IOException, CustomException {
//		try {
//			System.out.println("try block executed !");
//			//throw new NullPointerException("Null pointer hai re baba!!");
//		}catch(Exception e) {
//			System.out.println("Catch block executed !! ");
//			e.printStackTrace();
//			System.out.println(e.getMessage());
//		}
//		finally {
//			System.out.println("Finally block executed !!");
//		}
		// D:\KISHAN.K\GIT-LearningInterviewQuestions\InterviewQuestionsPractice\src\main\java\com\learning\interview\questions\java\questions\java8
//		try (BufferedReader br = new BufferedReader(new FileReader("D:/KISHAN.K/GIT-LearningInterviewQuestions/InterviewQuestionsPractice/src/main/java/com/learning/interview/questions/java/questions/java8/fileName.txt"))){
//			System.out.println("try block executed !!!!!");
//		}
		
		if(true) {
			throw new CustomException("Custom exception called ");
		}
	}
}
