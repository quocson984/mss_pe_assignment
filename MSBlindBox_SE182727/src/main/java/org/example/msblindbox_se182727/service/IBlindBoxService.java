package org.example.msblindbox_se182727.service;

import org.example.msblindbox_se182727.entity.BlindBoxes;

import java.util.List;

public interface IBlindBoxService {
    List<BlindBoxes> findAll();
    BlindBoxes createBlindBox (BlindBoxes blindBoxes);
    BlindBoxes updateBlindBox (Integer id, BlindBoxes blindBoxes);
    void deleteBlindBox (Integer id);
}
