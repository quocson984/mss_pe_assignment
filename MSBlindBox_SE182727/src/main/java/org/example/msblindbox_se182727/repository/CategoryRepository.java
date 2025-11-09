package org.example.msblindbox_se182727.repository;

import org.example.msblindbox_se182727.entity.BlindBoxCategories;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<BlindBoxCategories,Integer> {
}
