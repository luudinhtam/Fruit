package com.luudinhtam.fruitapi.controller;


import com.luudinhtam.fruitapi.entity.Fruit;
import com.luudinhtam.fruitapi.service.FruitService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@Tag(name = "Fruit APIs", description = "All endpoints to manipulate fruits ")
@RequestMapping("/api/fruits")
@RequiredArgsConstructor()
public class FruitController {

    private final FruitService fruitService;

//    @Autowired
//    public FruitController(FruitService fruitService) {
//        this.fruitService = fruitService;
//    }

    //

    @GetMapping
    public ResponseEntity<List<Fruit>> getAllFruits() {
        return ResponseEntity.ok(fruitService.findAll());
    }

    @GetMapping("/page")
    public ResponseEntity<Page<Fruit>> getPage(@RequestParam(defaultValue = "0") int page,
                                               @RequestParam(defaultValue = "3") int size) {

        return ResponseEntity.ok(fruitService.getPage(page, size));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Fruit> getOneFruit(@PathVariable Long id) {
        return ResponseEntity.ok(fruitService.findById(id));
    }

    @GetMapping("/types")
    public ResponseEntity<List<String>> getTypes() {

        return  ResponseEntity.ok(fruitService.getAllTypes());
    }

    @PostMapping("/save")
    public ResponseEntity<Fruit> saveFruit(@Valid @RequestBody Fruit fruit) {
        return ResponseEntity.status(HttpStatus.CREATED).body(fruitService.save(fruit));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Fruit> updateById(@Valid @PathVariable Long id, @RequestBody Fruit fruit) {
        return ResponseEntity.status(HttpStatus.OK).body(fruitService.updateById(id, fruit));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        fruitService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

}
