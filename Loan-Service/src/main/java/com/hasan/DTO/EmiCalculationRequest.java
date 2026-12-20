package com.hasan.DTO;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class EmiCalculationRequest {

	private BigDecimal principalAmount;

	private BigDecimal interestRate;

	private Integer tenureMonths;
}