package com.coosiks.mslift.repository;

import com.coosiks.mslift.entity.FoodProduct;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface FoodProductRepository extends JpaRepository<FoodProduct, UUID> {
}