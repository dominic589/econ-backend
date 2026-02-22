package com.react.econ_frontend.service;

import com.react.econ_frontend.model.Product;
import com.react.econ_frontend.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    ProductRepo Repo;

    public List<Product> getAllProd() {
        return Repo.findAll();
    }

    public Product getProductById(int id) {
        return Repo.findById(id).orElse(new Product());
    }

        public Product addproduct(Product product, MultipartFile imageFile) throws IOException {
            if (product.getAvailable() == null) {
                product.setAvailable(false);
            }

            product.setImageName(imageFile.getOriginalFilename());
            product.setImageType(imageFile.getContentType());
            product.setImageData(imageFile.getBytes());
            return Repo.save(product);
        }

    public Product updateproduct(int id, Product product, MultipartFile imageFile) throws IOException {
        product.setImageName(imageFile.getOriginalFilename());
        product.setImageType(imageFile.getContentType());
        product.setImageData(imageFile.getBytes());
        return Repo.save(product);
    }

    public void deleteproduct(int id) {
        Repo.deleteById(id);
    }

    public List<Product> searchProduct(String keyword) {
        return Repo.searchProduct(keyword);
    }
}

// public Product getProdByQuantity(int quantity) {
//        return Repo.getprodbyquantity(quantity);
//    }

