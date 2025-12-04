package com.tuempresa.franchise.dto;
import jakarta.validation.constraints.NotBlank;

public record FranchiseRequest(
        @NotBlank(message = "El nombre es obligatorio") String name
) {
}
