package org.example.projectbackend.repository;

import org.example.projectbackend.entity.items.Material;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MaterialRepository extends JpaRepository<Material, Integer> {

    Material findByName(String name);
}
