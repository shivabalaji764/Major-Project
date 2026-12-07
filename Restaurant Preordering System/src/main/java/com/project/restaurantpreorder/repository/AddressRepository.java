package com.project.restaurantpreorder.repository;

import com.project.restaurantpreorder.dto.projection.AddressLocationProjection;
import com.project.restaurantpreorder.model.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface AddressRepository extends JpaRepository<Address, Long> {
    @Modifying
    @Query("""
        UPDATE Address a
        SET a.isDefault = false
        WHERE a.customerProfile.accountId = :customerId
    """)
    void clearDefaultAddress(@Param("customerId") Long customerId);

    Optional<AddressLocationProjection> findAddressById(Long id);
}
