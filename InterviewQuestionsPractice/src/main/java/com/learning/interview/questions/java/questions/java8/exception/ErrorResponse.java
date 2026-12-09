package com.learning.interview.questions.java.questions.java8.exception;

public class ErrorResponse {
	public String exceptionMessage;
	public String expectionStatus;
	public ErrorResponse() {
		super();
		// TODO Auto-generated constructor stub
	}
	public ErrorResponse(String exceptionMessage, String expectionStatus) {
		super();
		this.exceptionMessage = exceptionMessage;
		this.expectionStatus = expectionStatus;
	}
	@Override
	public String toString() {
		return "ErrorResponse [exceptionMessage=" + exceptionMessage + ", expectionStatus=" + expectionStatus + "]";
	}
	public String getExceptionMessage() {
		return exceptionMessage;
	}
	public void setExceptionMessage(String exceptionMessage) {
		this.exceptionMessage = exceptionMessage;
	}
	public String getExpectionStatus() {
		return expectionStatus;
	}
	public void setExpectionStatus(String expectionStatus) {
		this.expectionStatus = expectionStatus;
	}
	
	
}
