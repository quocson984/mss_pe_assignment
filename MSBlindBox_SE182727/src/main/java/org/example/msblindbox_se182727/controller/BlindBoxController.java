package org.example.msblindbox_se182727.controller;

import org.example.msblindbox_se182727.entity.BlindBoxes;
import org.example.msblindbox_se182727.service.BlindBoxService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("blindbox")
public class BlindBoxController {
    @Autowired
    private BlindBoxService blindBoxService;

    @GetMapping
    public ResponseEntity<List<BlindBoxes>> getAll (){
        return ResponseEntity.ok(blindBoxService.findAll());
    }

    @PostMapping
    public ResponseEntity<BlindBoxes> createBlindBox(@RequestBody BlindBoxes blindBoxes){
        return ResponseEntity.ok(blindBoxService.createBlindBox(blindBoxes));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BlindBoxes> updateBlindBox(@PathVariable Integer id,@RequestBody BlindBoxes blindBoxes){
        return ResponseEntity.ok(blindBoxService.updateBlindBox(id, blindBoxes));
    }

    @DeleteMapping("/{id}")
    public void deleteBlindBox(@PathVariable Integer id){
        blindBoxService.deleteBlindBox(id);
    }
}
