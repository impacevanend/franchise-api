package com.tuempresa.franchise.repository;

import com.tuempresa.franchise.model.Branch;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BranchRepository extends MongoRepository<Branch, String> {
    List<Branch> findByFranchiseId(String franchiseId);
}
