package com.example.laboratorio2.service.impl;

import com.example.laboratorio2.entity.Pirate;
import com.example.laboratorio2.repository.PirateRepository;
import com.example.laboratorio2.service.PirateService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PirateServiceImpl implements PirateService {

    private final PirateRepository pirateRepository;

    @Override
    public Pirate createPirate(Pirate pirate) {
        return pirateRepository.save(pirate);
    }

    @Override
    public List<Pirate> getAllPirates() {
        return pirateRepository.findAll();
    }

    @Override
    public Pirate getPirateById(UUID id) {
        return pirateRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("¡Pirata no encontrado en los 7 mares!"));
    }

    @Override
    public Pirate updatePirate(UUID id, Pirate pirateDetails) {
        Pirate existingPirate = getPirateById(id);
        existingPirate.setName(pirateDetails.getName());
        existingPirate.setBounty(pirateDetails.getBounty());
        existingPirate.setCrew(pirateDetails.getCrew());
        existingPirate.setIsAlive(pirateDetails.getIsAlive());

        return pirateRepository.save(existingPirate);
    }

    @Override
    public void deletePirate(UUID id) {
        Pirate existingPirate = getPirateById(id);
        pirateRepository.delete(existingPirate);
    }
}