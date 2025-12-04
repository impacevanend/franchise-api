package com.tuempresa.franchise.dto;
import jakarta.validation.constraints.NotBlank;

public record BranchRequest(
        @NotBlank(message = "El nombre es obligatorio") String name,
        @NotBlank(message = "El ID de la franquicia es obligatorio") String franchiseId
) {
}
