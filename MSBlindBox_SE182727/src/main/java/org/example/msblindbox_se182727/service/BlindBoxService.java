package org.example.msblindbox_se182727.service;

import org.example.msblindbox_se182727.entity.BlindBoxes;
import org.example.msblindbox_se182727.repository.BlindBoxRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BlindBoxService implements IBlindBoxService {
    @Autowired
    private BlindBoxRepository blindBoxRepository;

    @Override
    public List<BlindBoxes> findAll() {
        return blindBoxRepository.findAll();
    }

    @Override
    public BlindBoxes createBlindBox(BlindBoxes blindBoxes) {
        return blindBoxRepository.save(blindBoxes);
    }

    @Override
    public BlindBoxes updateBlindBox(Integer id, BlindBoxes blindBoxes) {
        if(blindBoxRepository.existsById(id)){
            blindBoxes.setBlindBoxId(id);
            return blindBoxRepository.save(blindBoxes);
        }
        return null;
    }

    @Override
    public void deleteBlindBox(Integer id) {
        blindBoxRepository.deleteById(id);
    }
}
