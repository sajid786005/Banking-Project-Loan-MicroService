package com.hasan.DTO;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class LoanRepaymentRequest {

	@NotNull
	private BigDecimal amount;

	private String remarks;
}