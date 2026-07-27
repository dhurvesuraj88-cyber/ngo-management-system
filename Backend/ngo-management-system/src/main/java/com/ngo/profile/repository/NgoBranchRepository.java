package com.ngo.profile.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.profile.entity.NgoBranch;

@Repository
public interface NgoBranchRepository extends JpaRepository<NgoBranch, Long> {

    List<NgoBranch> findByNgoId(Long ngoId);
    Optional<NgoBranch> findByIdAndDeletedFalse(Long id);
    
    List<NgoBranch> findByNgoIdAndDeletedFalse(Long ngoId);

    Optional<NgoBranch> findByNgoIdAndIdAndDeletedFalse(Long ngoId,
                                                        Long branchId);
    
    boolean existsByBranchCode(String branchCode);
    
    
}