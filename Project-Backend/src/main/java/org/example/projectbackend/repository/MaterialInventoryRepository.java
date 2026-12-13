package org.example.projectbackend.repository;

import org.example.projectbackend.entity.MaterialInventory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MaterialInventoryRepository extends JpaRepository<MaterialInventory,Integer> {

}
