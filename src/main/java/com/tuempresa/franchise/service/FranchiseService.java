package com.tuempresa.franchise.service;

import com.tuempresa.franchise.dto.FranchiseRequest;
import com.tuempresa.franchise.dto.TopProductResponse;
import com.tuempresa.franchise.dto.UpdateNameRequest;
import com.tuempresa.franchise.exception.ResourceNotFoundException;
import com.tuempresa.franchise.model.Branch;
import com.tuempresa.franchise.model.Franchise;
import com.tuempresa.franchise.model.Product;
import com.tuempresa.franchise.repository.BranchRepository;
import com.tuempresa.franchise.repository.FranchiseRepository;
import com.tuempresa.franchise.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FranchiseService {
    private final FranchiseRepository franchiseRepository;
    private final BranchRepository branchRepository;
    private final ProductRepository productRepository;

    public Franchise addFranchise(FranchiseRequest request) {
        Franchise franchise = new Franchise();
        franchise.setName(request.name());
        return franchiseRepository.save(franchise);
    }

    public Franchise updateFranchiseName(String id, UpdateNameRequest request) {
        Franchise franchise = franchiseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Franquicia no encontrada"));
        franchise.setName(request.name());
        return franchiseRepository.save(franchise);
    }

    // lógica producto con más stock por sucursal
    public List<TopProductResponse> getTopProductsByFranchise(String franchiseId) {
        // Validar que la franquicia existe
        if (!franchiseRepository.existsById(franchiseId)) {
            throw new ResourceNotFoundException("Franquicia no encontrada");
        }

        List<Branch> branches = branchRepository.findByFranchiseId(franchiseId);
        List<TopProductResponse> response = new ArrayList<>();

        for (Branch branch : branches) {
            // Busqueda de todos los productos de la sucursal
            List<Product> products = productRepository.findByBranchId(branch.getId());

            //Encontrar el mayor stock
            products.stream()
                    .max(Comparator.comparingInt(Product::getStock))
                    .ifPresent(topProduct -> {
                        response.add(new TopProductResponse(
                                branch.getName(),
                                topProduct.getName(),
                                topProduct.getStock()
                        ));
                    });
        }
        return response;
    }
}
