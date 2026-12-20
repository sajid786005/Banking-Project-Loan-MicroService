package com.hasan.client;

import java.math.BigDecimal;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import com.hasan.DTO.AccountValidationResponse;
import com.hasan.DTO.BalanceUpdateRequest;
import com.hasan.DTO.CustomerResponse;
import com.hasan.entity.Account;
import com.hasan.exception.ServiceUnavailableException;

@Component
public class ClientFallback implements AccountClient, CustomerClient{

	@Override
	public CustomerResponse getCustomer(Long id) {
		 throw new ServiceUnavailableException(
		            "Customer Service is currently unavailable. "
		            + "Please try again later."
		        );
	}

	@Override
	public ResponseEntity<Account> getAccount(Long accountId) {
		 throw new ServiceUnavailableException(
		            "Account Service is currently unavailable. "
		            + "Please try again later."
		        );
	}

	@Override
	public ResponseEntity<AccountValidationResponse> validation(String accNo) {
		 throw new ServiceUnavailableException(
		            "Account Service is currently unavailable. "
		            + "Please try again later."
		        );
	}

	@Override
	public ResponseEntity<BigDecimal> getBalance(String accNo) {
		 throw new ServiceUnavailableException(
		            "Account Service is currently unavailable. "
		            + "Please try again later."
		        );
	}

	@Override
	public ResponseEntity<String> updateBalance(BalanceUpdateRequest req) {
		 throw new ServiceUnavailableException(
		            "Account Service is currently unavailable. "
		            + "Please try again later."
		        );
	}

}
