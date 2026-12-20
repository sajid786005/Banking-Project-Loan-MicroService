package com.hasan.exception;

@SuppressWarnings("serial")
public class LoanNotFoundException extends RuntimeException{

	public LoanNotFoundException(String msg) {
		super(msg);
	}
}
