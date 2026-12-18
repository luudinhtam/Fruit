package com.luudinhtam.fruitapi.config;

import com.luudinhtam.fruitapi.entity.Fruit;
import com.luudinhtam.fruitapi.repository.FruitRepo;
import com.luudinhtam.fruitapi.service.FruitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private FruitService fruitService;

    @Autowired
    public DataInitializer(FruitService fruitService) {
        this.fruitService = fruitService;
    }

    @Override
    public void run(String... args) throws Exception {

        // User Builder of Lombok
        List<Fruit> fruits = List.of(

                Fruit.builder()
                        .name("Mang cau")
                        .description("Mang cau la 1 loai trai cay")
                        .price(30_000)
                        .build(),
                Fruit.builder()
                        .name("Sung")
                        .description("Sung la 1 loai trai cay")
                        .price(40_000)
                        .build(),
                Fruit.builder()
                        .name("Dua")
                        .description("Dua la 1 loai trai cay")
                        .price(50_000)
                        .build(),
                Fruit.builder()
                        .name("Du du")
                        .description("Du du la 1 loai trai cay")
                        .price(50_000)
                        .build(),
                Fruit.builder()
                        .name("Xoai")
                        .description("Xoai la 1 loai trai cay")
                        .price(50_000)
                        .build()
        );

        fruitService.saveAll(fruits);

    }

}
