package org.example.msblindbox_se182727.repository;

import org.example.msblindbox_se182727.entity.BlindBoxes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BlindBoxRepository extends JpaRepository<BlindBoxes, Integer> {
}
