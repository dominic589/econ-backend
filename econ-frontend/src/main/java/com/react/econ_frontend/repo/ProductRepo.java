package com.react.econ_frontend.repo;

import com.react.econ_frontend.model.Product;
import jakarta.persistence.Id;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Repository
public interface ProductRepo extends JpaRepository<Product,Integer> {
    @Query("SELECT p from Product p WHERE " +
            "LOWER(p.name) LIKE LOWER (CONCAT ('%' , :keyword, '%')) OR "+
            "LOWER(p.description) LIKE LOWER (CONCAT ('%' , :keyword, '%')) OR "+
            "LOWER(p.brand) LIKE LOWER (CONCAT ('%' , :keyword, '%')) OR "+
            "LOWER(p.category) LIKE LOWER (CONCAT ('%' , :keyword, '%'))")

    List<Product> searchProduct(@RequestParam String keyword);
}
