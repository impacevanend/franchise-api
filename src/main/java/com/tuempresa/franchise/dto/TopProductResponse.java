package com.tuempresa.franchise.dto;

public record TopProductResponse(
        String branchName,
        String productName,
        Integer stock
) {
}
