package com.tuempresa.franchise.controller;

import com.tuempresa.franchise.dto.ProductRequest;
import com.tuempresa.franchise.dto.UpdateNameRequest;
import com.tuempresa.franchise.dto.UpdateStockRequest;
import com.tuempresa.franchise.model.Product;
import com.tuempresa.franchise.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Tag(name = "Productos", description = "Gestión de inventario")
public class ProductController {
    private final ProductService productService;

    @PostMapping("/branches/{branchId}/products")
    @Operation(summary = "Agregar nuevo producto a una sucursal")
    public ResponseEntity<Product> addProduct(@PathVariable String branchId, @RequestBody @Valid ProductRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(productService.addProduct(branchId, request));
    }

    @DeleteMapping("/products/{id}")
    @Operation(summary = "Eliminar un producto")
    public ResponseEntity<Void> deleteProduct(@PathVariable String id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/products/{id}/stock")
    @Operation(summary = "Modificar stock de un producto")
    public ResponseEntity<Product> updateStock(@PathVariable String id, @RequestBody @Valid UpdateStockRequest request) {
        return ResponseEntity.ok(productService.updateStock(id, request));
    }

    @PatchMapping("/products/{id}/name")
    @Operation(summary = "Actualizar nombre del producto")
    public ResponseEntity<Product> updateName(@PathVariable String id, @RequestBody @Valid UpdateNameRequest request) {
        return ResponseEntity.ok(productService.updateProductName(id, request));
    }
}
