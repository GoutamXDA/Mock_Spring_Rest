package com.stallbooking.repository;

import com.stallbooking.entity.StallEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StallRepository extends JpaRepository<StallEntity, Long> {
    Optional<StallEntity> findByVenueIgnoreCase(String venue);
}