package com.luudinhtam.fruitapi.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Fruit")
@NoArgsConstructor
@AllArgsConstructor
@Builder    // Programming Technique: Builder Pattern
            // Use dot . .build() create needed object
            // . is set function for a creating object
            // Flexible for creating an object without needing all parameters
public class Fruit {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false, columnDefinition = "nvarchar(30)")
    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 20, message = "Name must be in 2 and 20 characters")
    private String name;

    @Column(columnDefinition = "nvarchar(100)")
    @Size(max = 100, message = "Name must under 100 characters")
    private String description;

    @Positive(message = "Price must be a positive number")
    @Min(value = 5_000, message = "Price must be greater than 5.000")
    @Max(value = 5_000_000, message = "Price must be lower than 5.000.000")
    private double price;

}
