package com.ngo.vendormanagement.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.vendormanagement.entity.VendorRegistration;

@Repository
public interface VendorRegistrationRepository extends JpaRepository<VendorRegistration, Long> {

    Optional<VendorRegistration> findByVendorCode(String vendorCode);

    Optional<VendorRegistration> findByEmail(String email);

    Optional<VendorRegistration> findByMobileNumber(String mobileNumber);

    Optional<VendorRegistration> findByGstNumber(String gstNumber);

    Optional<VendorRegistration> findByPanNumber(String panNumber);

    boolean existsByVendorCode(String vendorCode);

    boolean existsByEmail(String email);

    boolean existsByMobileNumber(String mobileNumber);

    boolean existsByGstNumber(String gstNumber);

    boolean existsByPanNumber(String panNumber);

}