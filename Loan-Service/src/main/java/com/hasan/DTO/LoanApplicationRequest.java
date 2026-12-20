package com.hasan.DTO;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoanApplicationRequest {

	@NotNull
	private Long customerId;

	@NotNull
	private Long accountId;

	@NotBlank
	private String loanType;

	@NotNull
	@Positive
	private BigDecimal loanAmount;

	@NotNull
	private Integer tenureMonths;
}