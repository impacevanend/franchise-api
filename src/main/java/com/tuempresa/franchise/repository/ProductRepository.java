package com.tuempresa.franchise.repository;

import com.tuempresa.franchise.model.Product;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductRepository extends MongoRepository<Product, String>{
    List<Product> findByBranchId(String branchId);
}
