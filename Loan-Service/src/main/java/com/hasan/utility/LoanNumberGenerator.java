package com.hasan.utility;

import org.springframework.stereotype.Component;

@Component
public class LoanNumberGenerator {

	public String generate() {

		return "LOAN" + System.currentTimeMillis();
	}
}