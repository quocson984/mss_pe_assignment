package org.example.msblindbox_se182727.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BlindBoxCategories {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer categoryId;
    @Column(length = 255)
    private String categoryName;
    @Column(columnDefinition = "Text")
    private String description;
    @Column(length = 50)
    private String rarityLevel;
    @Column(length = 100)
    private String priceRange;
}
