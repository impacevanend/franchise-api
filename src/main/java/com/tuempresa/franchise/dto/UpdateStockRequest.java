package com.tuempresa.franchise.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record UpdateStockRequest(@NotNull(message = "El stock es obligatorio") @Min(0) Integer stock) {
}
