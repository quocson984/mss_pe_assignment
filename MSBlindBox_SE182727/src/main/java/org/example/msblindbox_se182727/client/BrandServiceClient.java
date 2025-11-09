package org.example.msblindbox_se182727.client;

import org.example.msblindbox_se182727.dto.BrandDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "brand-service", url = "http://localhost:8083")
public interface BrandServiceClient {
    @GetMapping("/brand/{id}")
    BrandDTO getBrand(@PathVariable Integer id);
}
