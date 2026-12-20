package com.hasan.DTO;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoanRejectionRequest {

	@NotBlank
	private String rejectionReason;
}