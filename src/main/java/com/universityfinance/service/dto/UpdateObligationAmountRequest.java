package com.universityfinance.service.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public record UpdateObligationAmountRequest(@NotNull @DecimalMin(value = "0") BigDecimal amount) {}
