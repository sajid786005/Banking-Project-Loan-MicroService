package com.hasan.DTO;

import java.math.BigDecimal;

import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Component
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BalanceUpdateRequest {

	private String accountNumber;

	private BigDecimal amount;

	private String operation;
}