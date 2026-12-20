package com.hasan.kafka;

import java.time.LocalDateTime;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.hasan.entity.Loan;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class KafkaProducerService {

	private final KafkaTemplate<String, Object> kafkaTemplate;

	public void publishLoanApplied(Loan loan) {

		LoanEvent event = LoanEvent.builder().eventType("LOAN_APPLIED").loanNumber(loan.getLoanNumber())
				.customerId(loan.getCustomerId()).amount(loan.getPrincipalAmount()).status(loan.getLoanStatus())
				.eventTime(LocalDateTime.now()).build();

		kafkaTemplate.send("loan-applied", event);
	}

	public void publishLoanApproved(Loan loan) {

		LoanEvent event = LoanEvent.builder().eventType("LOAN_APPROVED").loanNumber(loan.getLoanNumber())
				.customerId(loan.getCustomerId()).amount(loan.getPrincipalAmount()).status(loan.getLoanStatus())
				.eventTime(LocalDateTime.now()).build();

		kafkaTemplate.send("loan-approved", event);
	}

	public void publishLoanRejected(Loan loan) {

		LoanEvent event = LoanEvent.builder().eventType("LOAN_REJECTED").loanNumber(loan.getLoanNumber())
				.customerId(loan.getCustomerId()).amount(loan.getPrincipalAmount()).status(loan.getLoanStatus())
				.eventTime(LocalDateTime.now()).build();

		kafkaTemplate.send("loan-rejected", event);
	}

	public void publishLoanDisbursed(Loan loan) {

		LoanEvent event = LoanEvent.builder().eventType("LOAN_DISBURSED").loanNumber(loan.getLoanNumber())
				.customerId(loan.getCustomerId()).amount(loan.getPrincipalAmount()).status(loan.getLoanStatus())
				.eventTime(LocalDateTime.now()).build();

		kafkaTemplate.send("loan-disbursed", event);
	}

	public void publishLoanClosed(Loan loan) {

		LoanEvent event = LoanEvent.builder().eventType("LOAN_CLOSED").loanNumber(loan.getLoanNumber())
				.customerId(loan.getCustomerId()).amount(loan.getPrincipalAmount()).status(loan.getLoanStatus())
				.eventTime(LocalDateTime.now()).build();

		kafkaTemplate.send("loan-closed", event);
	}
}
