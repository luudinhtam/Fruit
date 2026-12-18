package com.luudinhtam.fruitapi.config;

import com.luudinhtam.fruitapi.entity.Fruit;
import com.luudinhtam.fruitapi.repository.FruitRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private FruitRepo fruitRepo;

    @Autowired
    public DataInitializer(FruitRepo fruitRepo) {
        this.fruitRepo = fruitRepo;
    }

    @Override
    public void run(String... args) throws Exception {

        // User Builder of Lombok
        Fruit cau = Fruit.builder()
                .name("Mang cau")
                .description("Mang cau la 1 loai trai cay")
                .price(30_000)
                .build();
        Fruit sung = Fruit.builder()
                .name("Sung")
                .description("Sung la 1 loai trai cay")
                .price(40_000)
                .build();
        Fruit dua = Fruit.builder()
                .name("Dua")
                .description("Dua la 1 loai trai cay")
                .price(50_000)
                .build();

        fruitRepo.save(cau);
        fruitRepo.save(sung);
        fruitRepo.save(dua);
    }

}
