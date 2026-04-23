package com.example.pnclaboratorio1.service;

import com.example.pnclaboratorio1.domain.entity.Treasure;
import com.example.pnclaboratorio1.repository.TreasureRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TreasureService {
    private final TreasureRepository treasureRepository;

    public List<Treasure> getAllTreasures() {
        return treasureRepository.findAll();
    }

    public List<Treasure> getByPrice() {
        return treasureRepository.findAll().stream()
                .sorted((e1, e2) -> Double.compare(e2.getPrice(), e1.getPrice())) // De mayor a menor
                .toList();
    }
    public Optional<Treasure> getMaxPriced() {
        return treasureRepository.findAll().stream()
                .max((e1, e2) -> Double.compare(e1.getPrice(), e2.getPrice()));
    }
    public List<Treasure> getLegendaryMaterials() {
        return treasureRepository.findAll().stream()
                .filter(t -> t.getRarity().equals("Legendario"))
                .toList();
    }
    public List<String> getLocations() {
        return treasureRepository.findAll().stream()
                .map(Treasure::getLocation)
                .distinct()
                .toList();
    }
}