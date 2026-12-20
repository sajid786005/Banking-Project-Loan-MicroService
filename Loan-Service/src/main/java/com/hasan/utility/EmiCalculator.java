package com.hasan.utility;

import java.math.BigDecimal;

import org.springframework.stereotype.Component;

@Component
public class EmiCalculator {

	public BigDecimal calculate(BigDecimal principal, BigDecimal annualRate, int months) {

		double p = principal.doubleValue();

		double r = annualRate.doubleValue() / 12 / 100;

		double emi = (p * r * Math.pow(1 + r, months)) / (Math.pow(1 + r, months) - 1);

		return BigDecimal.valueOf(emi);
	}
}