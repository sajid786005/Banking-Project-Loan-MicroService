package com.hasan.DTO;

import java.math.BigDecimal;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class EmiCalculationResponse {

    private BigDecimal emiAmount;

    private BigDecimal totalPayableAmount;

    private BigDecimal totalInterest;
}