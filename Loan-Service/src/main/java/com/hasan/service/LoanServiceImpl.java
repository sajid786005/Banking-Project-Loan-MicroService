package com.hasan.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.apache.kafka.common.errors.ResourceNotFoundException;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hasan.DTO.BalanceUpdateRequest;
import com.hasan.DTO.EmiCalculationRequest;
import com.hasan.DTO.EmiCalculationResponse;
import com.hasan.DTO.LoanApplicationRequest;
import com.hasan.DTO.LoanRepaymentRequest;
import com.hasan.DTO.LoanResponse;
import com.hasan.client.AccountClient;
import com.hasan.client.CustomerClient;
import com.hasan.entity.Account;
import com.hasan.entity.Loan;
import com.hasan.exception.BusinessException;
import com.hasan.exception.LoanNotFoundException;
import com.hasan.kafka.KafkaProducerService;
import com.hasan.mapper.LoanMapper;
import com.hasan.repository.LoanRepository;
import com.hasan.utility.EmiCalculator;
import com.hasan.utility.LoanNumberGenerator;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class LoanServiceImpl implements LoanService {

	private final LoanRepository repository;

	private final CustomerClient customerClient;

	private final AccountClient accountClient;

	private final LoanMapper mapper;

	private final EmiCalculator emiCalculator;

	private final LoanNumberGenerator generator;

	private final KafkaProducerService kafkaProducer;

	private Loan getLoanEntity(Long loanId) {

		return repository.findById(loanId).orElseThrow(() -> new ResourceNotFoundException("Loan Not Found"));
	}

	@Override
	@Caching(evict = { @CacheEvict(value = "customerLoans", key = "#request.customerId"),
			@CacheEvict(value = "allLoans", allEntries = true) })
	public LoanResponse applyLoan(LoanApplicationRequest request) {

		customerClient.getCustomer(request.getCustomerId());

		accountClient.getAccount(request.getAccountId());

		BigDecimal rate = getInterestRate(request.getLoanType());

		BigDecimal emi = emiCalculator.calculate(request.getLoanAmount(), rate, request.getTenureMonths());

		BigDecimal total = emi.multiply(BigDecimal.valueOf(request.getTenureMonths()));

		Loan loan = Loan.builder().loanNumber(generator.generate()).customerId(request.getCustomerId())
				.accountId(request.getAccountId()).loanType(request.getLoanType())
				.principalAmount(request.getLoanAmount()).interestRate(rate).tenureMonths(request.getTenureMonths())
				.emiAmount(emi).totalPayable(total).paidAmount(BigDecimal.ZERO).remainingAmount(total)
				.loanStatus("PENDING").appliedDate(LocalDateTime.now()).build();

		repository.save(loan);

		kafkaProducer.publishLoanApplied(loan);

		return mapper.map(loan);
	}

	@Override
	@Transactional(readOnly = true)
	@Cacheable(value = "loans", key = "#loanId", unless = "#result == null")
	public Loan getLoanById(Long loanId) {
		return repository.findById(loanId)
				.orElseThrow(() -> new LoanNotFoundException("Loan not exist with id: " + loanId));
	}

	@Override
	@Transactional(readOnly = true)
	@Cacheable(value = "customerLoans", key = "#customerId", unless = "#result == null")
	public List<LoanResponse> getLoansByCustomer(Long customerId) {

		List<Loan> loans = repository.findByCustomerId(customerId);

		if (loans.isEmpty()) {
			throw new LoanNotFoundException("No loan on customer with id: " + customerId);
		}

		return loans.stream().map(mapper::map).toList();
	}

	@Override
	@Caching(evict = { @CacheEvict(value = "loans", key = "#loanId"),
			@CacheEvict(value = "customerLoans", allEntries = true),
			@CacheEvict(value = "allLoans", allEntries = true) })
	public LoanResponse approveLoan(Long loanId, String approvedBy) {

		Loan loan = getLoanEntity(loanId);

		loan.setLoanStatus("APPROVED");

		loan.setApprovedBy(approvedBy);

		loan.setApprovedDate(LocalDateTime.now());

		repository.save(loan);

		kafkaProducer.publishLoanApproved(loan);

		return mapper.map(loan);
	}

	@Override

	@Caching(evict = { @CacheEvict(value = "loans", key = "#loanId"),
			@CacheEvict(value = "customerLoans", allEntries = true),
			@CacheEvict(value = "allLoans", allEntries = true) })
	public LoanResponse rejectLoan(Long loanId, String reason) {

		Loan loan = getLoanEntity(loanId);

		loan.setLoanStatus("REJECTED");
		loan.setApprovedBy(reason);
		loan.setApprovedDate(LocalDateTime.now());

		repository.save(loan);

		kafkaProducer.publishLoanRejected(loan);

		return mapper.map(loan);
	}

	@Override

	@Caching(evict = { @CacheEvict(value = "loans", key = "#loanId"),
			@CacheEvict(value = "customerLoans", allEntries = true),
			@CacheEvict(value = "allLoans", allEntries = true) })
	public LoanResponse disburseLoan(Long loanId) {

		Loan loan = getLoanEntity(loanId);

		Account account = accountClient.getAccount(loan.getAccountId()).getBody();

		BalanceUpdateRequest request = new BalanceUpdateRequest();

		request.setAccountNumber(account.getAccountNumber());

		request.setAmount(loan.getPrincipalAmount());

		request.setOperation("CREDIT");

		accountClient.updateBalance(request);

		loan.setLoanStatus("DISBURSED");

		loan.setDisbursedDate(LocalDateTime.now());

		repository.save(loan);

		kafkaProducer.publishLoanDisbursed(loan);

		return mapper.map(loan);
	}

	@Override

	@Caching(evict = { @CacheEvict(value = "loans", key = "#loanId"),
			@CacheEvict(value = "customerLoans", allEntries = true),
			@CacheEvict(value = "allLoans", allEntries = true) })
	public LoanResponse repayEmi(Long loanId, LoanRepaymentRequest request) {

		Loan loan = getLoanEntity(loanId);

		BigDecimal paid = loan.getPaidAmount().add(request.getAmount());

		BigDecimal remaining = loan.getRemainingAmount().subtract(request.getAmount());

		loan.setPaidAmount(paid);

		loan.setRemainingAmount(remaining);

		if (remaining.compareTo(BigDecimal.ZERO) <= 0) {

			loan.setLoanStatus("CLOSED");

			kafkaProducer.publishLoanClosed(loan);
		}

		repository.save(loan);

		return mapper.map(loan);
	}

	@Override

	@Caching(evict = { @CacheEvict(value = "loans", key = "#loanId"),
			@CacheEvict(value = "customerLoans", allEntries = true),
			@CacheEvict(value = "allLoans", allEntries = true) })
	public LoanResponse closeLoan(Long loanId) {

		Loan loan = getLoanEntity(loanId);

		if ((loan.getRemainingAmount().compareTo(BigDecimal.ZERO) > 0)
				&& !(loan.getLoanStatus().equalsIgnoreCase("rejected"))) {

			throw new BusinessException("Pending EMI Exists");
		}

		loan.setLoanStatus("CLOSED");

		repository.save(loan);

		kafkaProducer.publishLoanClosed(loan);

		return mapper.map(loan);
	}

	@Override
	public EmiCalculationResponse calculateEmi(EmiCalculationRequest request) {

		BigDecimal emi = emiCalculator.calculate(request.getPrincipalAmount(), request.getInterestRate(),
				request.getTenureMonths());

		BigDecimal total = emi.multiply(BigDecimal.valueOf(request.getTenureMonths()));

		return EmiCalculationResponse.builder().emiAmount(emi).totalPayableAmount(total)
				.totalInterest(total.subtract(request.getPrincipalAmount())).build();
	}

	private BigDecimal getInterestRate(String loanType) {

		return switch (loanType.toUpperCase()) {

		case "PERSONAL LOAN" -> new BigDecimal("12.50");

		case "HOME LOAN" -> new BigDecimal("8.50");

		case "CAR LOAN" -> new BigDecimal("9.25");

		case "EDUCATION LOAN" -> new BigDecimal("7.75");

		case "BUSINESS_LOAN" -> new BigDecimal("13.50");

		case "GOLD_LOAN" -> new BigDecimal("10.00");

		default -> throw new BusinessException("Invalid Loan Type : " + loanType);
		};
	}

	@Override
	@Transactional(readOnly = true)
	@Cacheable(value = "allLoans", key = "'all'", unless = "#result == null")
	public List<LoanResponse> getAll() {

		List<Loan> loans = repository.findAll();

		if (loans.isEmpty()) {
			throw new LoanNotFoundException("No loans is there");
		}

		return loans.stream().map(mapper::map).toList();
	}

}
