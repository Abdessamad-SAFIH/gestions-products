package com.bdcc.web;

import com.bdcc.entities.Product;
import com.bdcc.repository.ProductRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@CrossOrigin("*") 
public class ProductRestAPI {

    private ProductRepository productRepository;


    public ProductRestAPI(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping("/products")
    public List<Product> listProducts() {
        return productRepository.findAll();
    }

    @GetMapping("/products/{id}")
    public Product findById(@PathVariable(name = "id") Long id) {
        return productRepository.findById(id).get();
    }
}
