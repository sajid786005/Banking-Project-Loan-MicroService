package com.hasan.client;

import java.math.BigDecimal;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.hasan.DTO.AccountValidationResponse;
import com.hasan.DTO.BalanceUpdateRequest;
import com.hasan.entity.Account;

@FeignClient(name = "account-service", fallback = ClientFallback.class)
public interface AccountClient {

	@GetMapping("/accounts/{accountId}")
	public ResponseEntity<Account> getAccount(@PathVariable Long accountId);
	
	@GetMapping("/accounts/validate/{accNo}")
	public ResponseEntity<AccountValidationResponse> validation(@PathVariable String accNo);

	@GetMapping("/accounts/balance/{accNo}")
	public ResponseEntity<BigDecimal> getBalance(@PathVariable String accNo);

	@PutMapping("/accounts/updateBalance")
	public ResponseEntity<String> updateBalance(@RequestBody BalanceUpdateRequest req);
}
