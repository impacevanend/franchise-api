package com.tuempresa.franchise.controller;

import com.tuempresa.franchise.dto.BranchRequest;
import com.tuempresa.franchise.dto.FranchiseRequest;
import com.tuempresa.franchise.dto.TopProductResponse;
import com.tuempresa.franchise.dto.UpdateNameRequest;
import com.tuempresa.franchise.model.Branch;
import com.tuempresa.franchise.model.Franchise;
import com.tuempresa.franchise.service.BranchService;
import com.tuempresa.franchise.service.FranchiseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/franchises")
@RequiredArgsConstructor
@Tag(name = "Franquicias", description = "Gestión de franquicias y sucursales")
public class FranchiseController {

    private final FranchiseService franchiseService;
    private final BranchService branchService;

    @PostMapping
    @Operation(summary = "Crear una nueva franquicia")
    public ResponseEntity<Franchise> createFranchise(@RequestBody @Valid FranchiseRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(franchiseService.addFranchise(request));
    }

    @PatchMapping("/{id}/name")
    @Operation(summary = "Actualizar nombre de la franquicia")
    public ResponseEntity<Franchise> updateName(@PathVariable String id, @RequestBody @Valid UpdateNameRequest request) {
        return ResponseEntity.ok(franchiseService.updateFranchiseName(id, request));
    }

    @PostMapping("/{franchiseId}/branches")
    @Operation(summary = "Agregar una sucursal a una franquicia")
    public ResponseEntity<Branch> addBranchToFranchise(@PathVariable String franchiseId, @RequestBody @Valid BranchRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(branchService.addBranch(franchiseId, request));
    }

    @GetMapping("/{id}/top-products")
    @Operation(summary = "Obtener productos con mayor stock por sucursal")
    public ResponseEntity<List<TopProductResponse>> getTopProducts(@PathVariable String id) {
        return ResponseEntity.ok(franchiseService.getTopProductsByFranchise(id));
    }


}
