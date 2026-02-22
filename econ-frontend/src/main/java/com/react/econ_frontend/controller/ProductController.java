package com.react.econ_frontend.controller;

import com.react.econ_frontend.model.Product;
import com.react.econ_frontend.service.ProductService;
import jakarta.persistence.PreUpdate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.StreamingHttpOutputMessage;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class ProductController {

    @Autowired
    private ProductService service;


    @GetMapping("/product")
    public ResponseEntity<List<Product>> getAllProd() {
        return new ResponseEntity<>(service.getAllProd(), HttpStatus.OK);
    }

    @GetMapping("/product/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable int id) {
        Product product = service.getProductById(id);
        if (product != null)
            return new ResponseEntity<>(product, HttpStatus.OK);
        else
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }

    @PostMapping("/product")
    public ResponseEntity<?> addproduct(@RequestPart Product product,
                                        @RequestPart MultipartFile imageFile) {
        try {
            Product product1 = service.addproduct(product, imageFile);
            return new ResponseEntity<>(product1, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/product/{productId}/image")
    public ResponseEntity<byte[]> getImageByProductId(@PathVariable int productId) {
        Product product = service.getProductById(productId);
        byte[] imageFile = product.getImageData();
        return ResponseEntity.ok()
                .contentType(MediaType.valueOf(product.getImageType()))
                .body(imageFile);
    }

    @PutMapping("/product/{id}")
    public ResponseEntity<String> updateproduct(@PathVariable int id,
                                                @RequestPart Product product, @RequestPart MultipartFile imageFile) throws IOException {
        Product product1 = service.updateproduct(id, product, imageFile);
        if (product != null)
            return new ResponseEntity<>("updated successfully", HttpStatus.OK);
        else
            return new ResponseEntity<>("error updating product", HttpStatus.BAD_REQUEST);

    }

    @DeleteMapping("/product/{id}")
    public ResponseEntity<String> deleteproduct(@PathVariable int id) {
        Product product = service.getProductById(id);
        if (product != null) {
            service.deleteproduct(id);
            return new ResponseEntity<>("deleted", HttpStatus.OK);
        } else
            return new ResponseEntity<>("not found", HttpStatus.NOT_FOUND);
    }

    @GetMapping("/product/search")
        public ResponseEntity<List<Product>> searchProduct (@RequestParam String keyword){
            List<Product> products = service.searchProduct(keyword);
        System.out.println("searching with " + keyword);
            return new ResponseEntity<>(products, HttpStatus.OK);
        }
    }















