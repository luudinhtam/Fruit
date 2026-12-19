package com.luudinhtam.fruitapi.service;

import com.luudinhtam.fruitapi.entity.Fruit;
import com.luudinhtam.fruitapi.exception.DuplicateResourceException;
import com.luudinhtam.fruitapi.repository.FruitRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FruitService {

    private final FruitRepo fruitRepo;

//    @Autowired
//    public FruitService(FruitRepo fruitRepo) {
//        this.fruitRepo = fruitRepo;
//    }

    @Transactional(readOnly = true)
    public List<Fruit> getAll() {
        return fruitRepo.findAll();
    }

    @Transactional(readOnly = true)
    public Page<Fruit> getPage(int pageNo, int pageSize) {

        Pageable pageable = PageRequest.of(pageNo, pageSize);
        return fruitRepo.findAll(pageable);

    }

    @Transactional(readOnly = true)
    public List<String> getAllTypes() {
        return List.of("Trai cay tuoi",
                "Che bien san",
                "Trai cay say");
    }


    @Transactional(readOnly = true)
    public Fruit findById(Long id) {
        return fruitRepo.findById(id).orElseThrow(() -> new RuntimeException("Fruit not found"));
    }

    @Transactional(readOnly = false) 
    public Fruit save(Fruit fruit) {

        if (fruitRepo.existsFruitByNameIgnoreCase(fruit.getName())) {
            throw new DuplicateResourceException("Fruit already exists");
        }

        return fruitRepo.save(fruit);
    }

    @Transactional
    public List<Fruit> saveAll(List<Fruit> fruits) {

        return fruitRepo.saveAll(fruits);
    }

    @Transactional(readOnly = false)
    public void deleteById(Long id) {

        if (!fruitRepo.existsById(id)) {
            throw new RuntimeException("Fruit not found");
        }
        fruitRepo.deleteById(id);
    }

    @Transactional
    public Fruit updateById(Long id, Fruit fruit) {

        if (!fruitRepo.existsById(id)) {
            throw new RuntimeException("Fruit not found");
        }
        fruit.setId(id);
        return fruitRepo.save(fruit);
    }

}
