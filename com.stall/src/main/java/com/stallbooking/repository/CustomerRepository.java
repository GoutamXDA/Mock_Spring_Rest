package com.stallbooking.repository;

import com.stallbooking.entity.CustomerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CustomerRepository extends JpaRepository<CustomerEntity, Long> {
    Optional<CustomerEntity> findByEmailIdIgnoreCase(String emailId);

    // helper to list all emails by venue (join customer -> stall)
    List<CustomerEntity> findByStallEntity_VenueIgnoreCase(String venue);
}
