package com.react.econ_frontend.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;          // was int

    private String name;
    private String brand;
    private String description;         // make sure this matches frontend key
    private Double price;        // was double
    private String category;
    private Integer stockQuantity; // was int
    private String releaseDate;
    private Boolean available;     // was boolean

    @Lob
    private byte[] imageData;
    private String imageName;
    private String imageType;
}


