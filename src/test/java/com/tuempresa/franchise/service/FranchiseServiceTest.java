package com.tuempresa.franchise.service;

import com.tuempresa.franchise.dto.FranchiseRequest;
import com.tuempresa.franchise.dto.TopProductResponse;
import com.tuempresa.franchise.model.Branch;
import com.tuempresa.franchise.model.Franchise;
import com.tuempresa.franchise.model.Product;
import com.tuempresa.franchise.repository.BranchRepository;
import com.tuempresa.franchise.repository.FranchiseRepository;
import com.tuempresa.franchise.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class FranchiseServiceTest {
    @Mock
    private FranchiseRepository franchiseRepository;
    @Mock
    private BranchRepository branchRepository;
    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private FranchiseService franchiseService;

    // Verificar que al crear franquicia, se llama al repositorio
    @Test
    void addFranchise_ShouldReturnSavedFranchise() {

        FranchiseRequest request = new FranchiseRequest("McDonalds");
        Franchise franchiseMock = new Franchise();
        franchiseMock.setId("123");
        franchiseMock.setName("McDonalds");

        when(franchiseRepository.save(any(Franchise.class))).thenReturn(franchiseMock);


        Franchise result = franchiseService.addFranchise(request);


        assertNotNull(result);
        assertEquals("123", result.getId());
    }

    // Verificar que una sucursal tiene múltiples productos con diferentes stocks.
    @Test
    void getTopProducts_ShouldReturnMaxStockProduct() {
        String franchiseId = "fran-1";


        when(franchiseRepository.existsById(franchiseId)).thenReturn(true);

        Branch branch = new Branch();
        branch.setId("b1");
        branch.setName("Sede Norte");
        when(branchRepository.findByFranchiseId(franchiseId)).thenReturn(List.of(branch));

        Product p1 = new Product(); p1.setName("Bajito"); p1.setStock(10);
        Product p2 = new Product(); p2.setName("Alto"); p2.setStock(99); // Este debe ganar

        when(productRepository.findByBranchId("b1")).thenReturn(Arrays.asList(p1, p2));


        List<TopProductResponse> result = franchiseService.getTopProductsByFranchise(franchiseId);


        assertEquals(1, result.size());
        assertEquals("Alto", result.get(0).productName());
        assertEquals(99, result.get(0).stock());
    }
}
