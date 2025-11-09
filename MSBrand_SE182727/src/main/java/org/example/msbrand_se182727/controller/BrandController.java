package org.example.msbrand_se182727.controller;

import org.example.msbrand_se182727.entity.Brand;
import org.example.msbrand_se182727.service.BrandService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/brand")
public class BrandController {
    @Autowired
    private BrandService brandService;

    @GetMapping
    public ResponseEntity<List<Brand>> getAllBrands(){
        return ResponseEntity.ok(brandService.findAll());
    }

    @GetMapping("{id}")
    private ResponseEntity<Optional<Brand>> getBrandById(@PathVariable Integer id){
        return ResponseEntity.ok(brandService.findById(id));
    }

    @PostMapping
    public ResponseEntity<Brand> createBrand(@RequestBody Brand brand){
        return ResponseEntity.ok(brandService.createBrand(brand));
    }

    @PutMapping("{id}")
    public ResponseEntity<Brand> updateBrand(@PathVariable Integer id, @RequestBody Brand brand){
        return ResponseEntity.ok(brandService.updateBrand(id, brand));
    }

    @DeleteMapping("{id}")
    public void deleteBrand(@PathVariable Integer id){
        brandService.deleteBrand(id);
    }
}
