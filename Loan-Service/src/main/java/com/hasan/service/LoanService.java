package com.hasan.service;

import java.util.List;

import com.hasan.DTO.EmiCalculationRequest;
import com.hasan.DTO.EmiCalculationResponse;
import com.hasan.DTO.LoanApplicationRequest;
import com.hasan.DTO.LoanRepaymentRequest;
import com.hasan.DTO.LoanResponse;
import com.hasan.entity.Loan;

public interface LoanService {

	LoanResponse applyLoan(LoanApplicationRequest request);

	Loan getLoanById(Long loanId);
	
	List<LoanResponse> getAll();

	List<LoanResponse> getLoansByCustomer(Long customerId);

	LoanResponse approveLoan(Long loanId, String approvedBy);

	LoanResponse rejectLoan(Long loanId, String reason);

	LoanResponse disburseLoan(Long loanId);

	LoanResponse repayEmi(Long loanId, LoanRepaymentRequest request);

	LoanResponse closeLoan(Long loanId);

	EmiCalculationResponse calculateEmi(EmiCalculationRequest request);
}