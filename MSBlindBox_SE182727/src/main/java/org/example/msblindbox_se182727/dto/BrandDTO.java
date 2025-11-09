package org.example.msblindbox_se182727.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BrandDTO {
    private Integer brandId;
    private String brandName;
    private String countryOfOrigin;
}
