package com.hasan.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "loan")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Loan implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -1738177816537119871L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long loanId;

	private Long customerId;

	private Long accountId;

	private String loanNumber;

	private String loanType;

	private BigDecimal principalAmount;

	private BigDecimal interestRate;

	private Integer tenureMonths;

	private BigDecimal emiAmount;

	private BigDecimal totalPayable;

	private BigDecimal paidAmount;

	private BigDecimal remainingAmount;

	private String loanStatus;

	private String approvedBy;

	private LocalDateTime appliedDate;

	private LocalDateTime approvedDate;

	private LocalDateTime disbursedDate;
}