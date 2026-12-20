package com.hasan.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.hasan.DTO.LoanApplicationRequest;
import com.hasan.DTO.LoanRepaymentRequest;
import com.hasan.DTO.LoanResponse;
import com.hasan.entity.Loan;
import com.hasan.service.LoanService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/loans")
@RequiredArgsConstructor
public class LoanController {

	private final LoanService loanService;

	/**
	 * Apply Loan
	 */
	@PostMapping("/apply")
	public ResponseEntity<LoanResponse> applyLoan(@Valid @RequestBody LoanApplicationRequest request) {

		return ResponseEntity.status(HttpStatus.CREATED).body(loanService.applyLoan(request));
	}

	@GetMapping("/my-loans")
	public ResponseEntity<List<LoanResponse>> getMyLoans(@AuthenticationPrincipal Jwt jwt) {

		Long customerId = Long.valueOf(jwt.getSubject());

		return ResponseEntity.ok(loanService.getLoansByCustomer(customerId));
	}

	/**
	 * Get Loan By Id
	 */
	@GetMapping("/{loanId}")
	public ResponseEntity<Loan> getLoanById(@PathVariable Long loanId) {

		return ResponseEntity.ok(loanService.getLoanById(loanId));
	}

	@GetMapping("/all")
	public ResponseEntity<List<LoanResponse>> getAll() {

		return ResponseEntity.ok(loanService.getAll());
	}

	/**
	 * Get Customer Loans
	 */
	@GetMapping("/customer/{customerId}")
	public ResponseEntity<List<LoanResponse>> getCustomerLoans(@PathVariable Long customerId) {

		return ResponseEntity.ok(loanService.getLoansByCustomer(customerId));
	}

	/**
	 * Approve Loan
	 */
	@PutMapping("/{loanId}/approve")
	public ResponseEntity<LoanResponse> approveLoan(@PathVariable Long loanId, @RequestParam String approvedBy) {

		return ResponseEntity.ok(loanService.approveLoan(loanId, approvedBy));
	}

	/**
	 * Reject Loan
	 */
	@PutMapping("/{loanId}/reject")
	public ResponseEntity<LoanResponse> rejectLoan(@PathVariable Long loanId, @RequestParam String reason) {

		return ResponseEntity.ok(loanService.rejectLoan(loanId, reason));
	}

	/**
	 * Disburse Loan
	 */
	@PutMapping("/{loanId}/disburse")
	public ResponseEntity<LoanResponse> disburseLoan(@PathVariable Long loanId) {

		return ResponseEntity.ok(loanService.disburseLoan(loanId));
	}

	/**
	 * Repay EMI
	 */
	@PostMapping("/{loanId}/repay")
	public ResponseEntity<LoanResponse> repayEmi(@PathVariable Long loanId, @RequestBody LoanRepaymentRequest request) {

		return ResponseEntity.ok(loanService.repayEmi(loanId, request));
	}

	/**
	 * Close Loan
	 */
	@PutMapping("/{loanId}/close")
	public ResponseEntity<LoanResponse> closeLoan(@PathVariable Long loanId) {

		return ResponseEntity.ok(loanService.closeLoan(loanId));
	}

}