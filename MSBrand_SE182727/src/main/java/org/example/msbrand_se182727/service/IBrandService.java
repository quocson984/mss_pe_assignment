package org.example.msbrand_se182727.service;

import org.example.msbrand_se182727.entity.Brand;

import java.util.List;
import java.util.Optional;

public interface IBrandService {
    List<Brand> findAll();
    Optional<Brand> findById(Integer id);
    Brand createBrand(Brand brand);
    Brand updateBrand(Integer id, Brand brand);
    void deleteBrand(Integer id);
}
