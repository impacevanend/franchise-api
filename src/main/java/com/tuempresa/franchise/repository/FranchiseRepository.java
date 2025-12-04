package com.tuempresa.franchise.repository;

import com.tuempresa.franchise.model.Franchise;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FranchiseRepository extends MongoRepository<Franchise, String> {
}
