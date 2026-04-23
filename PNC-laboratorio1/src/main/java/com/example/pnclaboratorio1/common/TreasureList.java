package com.example.pnclaboratorio1.common;

import com.example.pnclaboratorio1.domain.entity.Treasure;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class TreasureList {
    private final List<Treasure> treasures;

    public TreasureList() {
        this.treasures = new ArrayList<>();

        this.treasures.add(Treasure.builder()
                .id(1)
                .name("Ámbar Rojo")
                .category("Mineral")
                .effect("Defensa")
                .price(30)
                .location("Volcán de Eldin")
                .rarity("Poco Común")
                .build());

        this.treasures.add(Treasure.builder()
                .id(2)
                .name("Ala de Keese")
                .category("Parte de Monstruo")
                .effect("Estamina")
                .price(15)
                .location("Llanura de Hyrule")
                .rarity("Legendario")
                .build());

        this.treasures.add(Treasure.builder()
                .id(3)
                .name("Pimienta Ardiente")
                .category("Planta")
                .effect("Corazones")
                .price(10)
                .location("Desierto Gerudo")
                .rarity("Común")
                .build());

        this.treasures.add(Treasure.builder()
                .id(4)
                .name("Plátano Bélico")
                .category("Comida")
                .effect("Ataque")
                .price(45)
                .location("Selva de Farone")
                .rarity("Raro")
                .build());
    }

    public List<Treasure> getTreasures() {
        return treasures;
    }
}