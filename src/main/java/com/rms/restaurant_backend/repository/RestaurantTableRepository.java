package com.rms.restaurant_backend.repository;

import com.rms.restaurant_backend.entity.RestaurantTableEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RestaurantTableRepository extends JpaRepository<RestaurantTableEntity, Long> {
    Optional<RestaurantTableEntity> findByCode(String code);

    boolean existsByCode(String code);

}

