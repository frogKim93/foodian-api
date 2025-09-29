package com.foodian.foodianapi.repository;

import com.foodian.foodianapi.model.Family;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FamilyRepository extends JpaRepository<Family, Long> {
    Family findByCode(String code);
}
