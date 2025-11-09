package org.example.msblindbox_se182727.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BlindBoxes {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer blindBoxId;
    @Column(length = 255)
    private String name;
    @Column(length = 50)
    private String rarity;
    private Long price;
    private LocalDate date;
    private Integer stock;
    private Integer brandId;
    @ManyToOne
    private BlindBoxCategories category;

}
