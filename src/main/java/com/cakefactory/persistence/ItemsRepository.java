package com.cakefactory.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ItemsRepository extends JpaRepository<ItemEntity, Long> {
    Optional<ItemEntity> findBySku(String sku);
}
