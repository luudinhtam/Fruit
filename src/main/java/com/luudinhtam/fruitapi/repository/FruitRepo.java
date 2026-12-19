package com.luudinhtam.fruitapi.repository;

import com.luudinhtam.fruitapi.entity.Fruit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FruitRepo extends JpaRepository<Fruit, Long> {

    public boolean existsFruitByNameIgnoreCase(String name);

}
