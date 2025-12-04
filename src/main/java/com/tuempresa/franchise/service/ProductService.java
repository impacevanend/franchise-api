package com.tuempresa.franchise.service;

import com.tuempresa.franchise.dto.ProductRequest;
import com.tuempresa.franchise.dto.UpdateNameRequest;
import com.tuempresa.franchise.dto.UpdateStockRequest;
import com.tuempresa.franchise.exception.ResourceNotFoundException;
import com.tuempresa.franchise.model.Product;
import com.tuempresa.franchise.repository.BranchRepository;
import com.tuempresa.franchise.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private final BranchRepository branchRepository;

    public Product addProduct(String branchId, ProductRequest request) {
        if (!branchRepository.existsById(branchId)) {
            throw new ResourceNotFoundException("Sucursal no encontrada");
        }
        Product product = new Product();
        product.setName(request.name());
        product.setStock(request.stock());
        product.setBranchId(branchId);
        return productRepository.save(product);
    }

    public void deleteProduct(String id) {
        if (!productRepository.existsById(id)) {
            throw new ResourceNotFoundException("Producto no encontrado");
        }
        productRepository.deleteById(id);
    }

    public Product updateStock(String id, UpdateStockRequest request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado"));
        product.setStock(request.stock());
        return productRepository.save(product);
    }

    public Product updateProductName(String id, UpdateNameRequest request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado"));
        product.setName(request.name());
        return productRepository.save(product);
    }
}
