package com.tuempresa.franchise.service;

import com.tuempresa.franchise.dto.BranchRequest;
import com.tuempresa.franchise.dto.UpdateNameRequest;
import com.tuempresa.franchise.exception.ResourceNotFoundException;
import com.tuempresa.franchise.model.Branch;
import com.tuempresa.franchise.repository.BranchRepository;
import com.tuempresa.franchise.repository.FranchiseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BranchService {
    private final BranchRepository branchRepository;
    private final FranchiseRepository franchiseRepository;

    public Branch addBranch(String franchiseId, BranchRequest request) {
        if (!franchiseRepository.existsById(franchiseId)) {
            throw new ResourceNotFoundException("Franquicia no encontrada");
        }
        Branch branch = new Branch();
        branch.setName(request.name());
        branch.setFranchiseId(franchiseId);
        return branchRepository.save(branch);
    }

    public Branch updateBranchName(String id, UpdateNameRequest request) {
        Branch branch = branchRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sucursal no encontrada"));
        branch.setName(request.name());
        return branchRepository.save(branch);
    }
}
