package com.luudinhtam.fruitapi.service.impl;

import com.luudinhtam.fruitapi.entity.Fruit;
import com.luudinhtam.fruitapi.exception.DuplicateResourceException;
import com.luudinhtam.fruitapi.repository.FruitRepo;
import com.luudinhtam.fruitapi.service.FruitService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FruitServiceImpl implements FruitService {

    private final FruitRepo fruitRepo;

//    @Autowired
//    public FruitService(FruitRepo fruitRepo) {
//        this.fruitRepo = fruitRepo;
//    }

    @Override
    @Transactional(readOnly = true)
    public List<Fruit> getAll() {
        return fruitRepo.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Fruit> getPage(int pageNo, int pageSize) {

        Pageable pageable = PageRequest.of(pageNo, pageSize);
        return fruitRepo.findAll(pageable);

    }

    @Override
    @Transactional(readOnly = true)
    public List<String> getAllTypes() {
        return List.of("Trai cay tuoi",
                "Che bien san",
                "Trai cay say");
    }

    @Override
    @Transactional(readOnly = true)
    public Fruit findById(Long id) {
        return fruitRepo.findById(id).orElseThrow(() -> new RuntimeException("Fruit not found"));
    }

    @Override
    @Transactional(readOnly = false) 
    public Fruit save(Fruit fruit) {

        if (fruitRepo.existsFruitByNameIgnoreCase(fruit.getName())) {
            throw new DuplicateResourceException("Fruit already exists");
        }

        return fruitRepo.save(fruit);
    }

    @Override
    @Transactional
    public List<Fruit> saveAll(List<Fruit> fruits) {

        return fruitRepo.saveAll(fruits);
    }

    @Override
    @Transactional(readOnly = false)
    public void deleteById(Long id) {

        if (!fruitRepo.existsById(id)) {
            throw new RuntimeException("Fruit not found");
        }
        fruitRepo.deleteById(id);
    }

    @Override
    @Transactional
    public Fruit updateById(Long id, Fruit fruit) {

        if (!fruitRepo.existsById(id)) {
            throw new RuntimeException("Fruit not found");
        }
        fruit.setId(id);
        return fruitRepo.save(fruit);
    }

}
