package org.example.msbrand_se182727.config;

import org.example.msbrand_se182727.entity.Brand;
import org.example.msbrand_se182727.repository.BrandRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitialize {
    @Autowired
    private BrandRepository brandRepository;

    @Bean
    public CommandLineRunner init(BrandRepository brandRepository) {
        return args -> {
            Brand brand = new Brand();
            brand.setBrandName("POP MART");
            brand.setCountryOfOrigin("China");
            brandRepository.save(brand);

            Brand brand2 = new Brand();
            brand2.setBrandName("Funko");
            brand2.setCountryOfOrigin("USA");
            brandRepository.save(brand2);

            Brand brand3 = new Brand();
            brand3.setBrandName("Kidrobot");
            brand3.setCountryOfOrigin("USA");
            brandRepository.save(brand3);
        };
    }
}
