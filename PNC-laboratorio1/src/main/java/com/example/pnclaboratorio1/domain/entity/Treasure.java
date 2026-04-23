package com.example.pnclaboratorio1.domain.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Treasure {
    private int id;
    private String name;
    private String category;
    private String effect;
    private int price;
    private String location;
    private String rarity;
}
