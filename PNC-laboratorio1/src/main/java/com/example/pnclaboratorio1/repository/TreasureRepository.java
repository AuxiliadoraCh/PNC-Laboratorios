package com.example.pnclaboratorio1.repository;

import com.example.pnclaboratorio1.common.TreasureList;
import com.example.pnclaboratorio1.domain.entity.Treasure;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class TreasureRepository {
    private final TreasureList listaTreasures;

    public List<Treasure> findAll() {
        return listaTreasures.getTreasures();
    }
}
