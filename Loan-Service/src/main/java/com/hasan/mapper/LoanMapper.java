package com.hasan.mapper;

import org.springframework.stereotype.Component;

import com.hasan.DTO.LoanResponse;
import com.hasan.entity.Loan;

@Component
public class LoanMapper {

	public LoanResponse map(Loan loan) {

		return LoanResponse.builder().loanId(loan.getLoanId()).loanNumber(loan.getLoanNumber())
				.customerId(loan.getCustomerId()).accountId(loan.getAccountId()).loanType(loan.getLoanType())
				.principalAmount(loan.getPrincipalAmount()).interestRate(loan.getInterestRate())
				.tenureMonths(loan.getTenureMonths()).emiAmount(loan.getEmiAmount())
				.totalPayable(loan.getTotalPayable()).paidAmount(loan.getPaidAmount())
				.remainingAmount(loan.getRemainingAmount()).loanStatus(loan.getLoanStatus())
				.appliedDate(loan.getAppliedDate()).build();
	}
}