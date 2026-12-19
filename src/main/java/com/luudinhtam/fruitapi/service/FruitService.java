package com.luudinhtam.fruitapi.service;

import com.luudinhtam.fruitapi.entity.Fruit;
import org.springframework.data.domain.Page;

import java.util.List;

public interface FruitService {

    public List<Fruit> getAll();
    public Page<Fruit> getPage(int pageNo, int pageSize);
    public List<String> getAllTypes();
    public Fruit findById(Long id);
    public Fruit save(Fruit fruit);
    public List<Fruit> saveAll(List<Fruit> fruits);
    public void deleteById(Long id);
    public Fruit updateById(Long id, Fruit fruit);

}
