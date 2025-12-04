package com.tuempresa.franchise.controller;

import com.tuempresa.franchise.dto.UpdateNameRequest;
import com.tuempresa.franchise.model.Branch;
import com.tuempresa.franchise.service.BranchService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/branches")
@RequiredArgsConstructor
@Tag(name = "Sucursales", description = "Operaciones directas sobre sucursales")
public class BranchController {
    private final BranchService branchService;

    @PatchMapping("/{id}/name")
    @Operation(summary = "Actualizar nombre de la sucursal")
    public ResponseEntity<Branch> updateName(@PathVariable String id, @RequestBody @Valid UpdateNameRequest request) {
        return ResponseEntity.ok(branchService.updateBranchName(id, request));
    }
}
