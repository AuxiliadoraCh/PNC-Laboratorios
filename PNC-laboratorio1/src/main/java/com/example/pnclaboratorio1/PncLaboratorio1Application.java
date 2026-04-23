package com.example.pnclaboratorio1;

import com.example.pnclaboratorio1.service.TreasureService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class PncLaboratorio1Application {

    public static void main(String[] args) {
        SpringApplication.run(PncLaboratorio1Application.class, args);
    }

    @Bean
    public CommandLineRunner run(TreasureService treasureService) {

        return args -> {

            System.out.println("=== Inventario de materiales y tesoros del reino de Hyrule ===");
            treasureService.getAllTreasures().forEach(t ->
                    System.out.println("[HYRULE-DB] Nombre: " + t.getName()
                            + " | Categoria: " + t.getCategory()
                            + " | Precio: " + t.getPrice() + " Rupias"
                    )
            );
            System.out.println("\n");

            System.out.println("=== Mayor a menor precio ===");
            treasureService.getByPrice().forEach(t ->
                    System.out.println("[HYRULE-DB] Nombre: " + t.getName()
                            + " | Categoria: " + t.getCategory()
                            + " | Precio: " + t.getPrice() + " Rupias"
                    )
            );
            System.out.println("\n");


            System.out.println("=== Material más caro ===");
            treasureService.getMaxPriced().ifPresent(t ->
                    System.out.println("[HYRULE-DB] Nombre: " + t.getName()
                            + " | Categoria: " + t.getCategory()
                            + " | Precio: " + t.getPrice() + " Rupias"
                    )
            );
            System.out.println("\n");

            System.out.println("=== Tesoros Legendarios ===");
            treasureService.getLegendaryMaterials().forEach(t ->
                    System.out.println("[HYRULE-DB] Nombre: " + t.getName()
                            + " | Categoria: " + t.getCategory()
                            + " | Precio: " + t.getPrice() + " Rupias"
                    )
            );
            System.out.println("\n");

            System.out.println("=== Ubicaciones ===");
            treasureService.getLocations().forEach(location ->
                    System.out.println("[HYRULE-DB] Ubicacion: " + location)
            );
        };
    }

}
