package com.ngo.inventory.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.inventory.entity.InventoryReturn;
import com.ngo.inventory.enums.ReturnCondition;
import com.ngo.inventory.enums.ReturnStatus;

@Repository
public interface InventoryReturnRepository extends JpaRepository<InventoryReturn, Long> {

    boolean existsByReturnNumber(String returnNumber);

    Optional<InventoryReturn> findByReturnNumber(String returnNumber);

    List<InventoryReturn> findByStatus(ReturnStatus status);

    List<InventoryReturn> findByReturnCondition(ReturnCondition returnCondition);

    List<InventoryReturn> findByReturnedBy(Long returnedBy);

    List<InventoryReturn> findByReturnDate(LocalDate returnDate);

    List<InventoryReturn> findByInventoryIssueIssueId(Long issueId);

}