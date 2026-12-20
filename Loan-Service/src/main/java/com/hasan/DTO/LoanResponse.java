package com.hasan.DTO;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoanResponse implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -6417894110443936715L;

	private Long loanId;

	private String loanNumber;

	private Long customerId;

	private Long accountId;

	private String loanType;

	private BigDecimal principalAmount;

	private BigDecimal interestRate;

	private Integer tenureMonths;

	private BigDecimal emiAmount;

	private BigDecimal totalPayable;

	private BigDecimal paidAmount;

	private BigDecimal remainingAmount;

	private String loanStatus;

	private LocalDateTime appliedDate;
}