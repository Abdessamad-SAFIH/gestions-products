package com.bdcc;

import com.bdcc.entities.Product;
import com.bdcc.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class WebMvcProductsApplication {

    public static void main(String[] args) {
        SpringApplication.run(WebMvcProductsApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(ProductRepository productRepository) {
        return args -> {
            Product p = Product.builder()
                    .name("Computer").price(45000).quantity(12)
                    .build();
            productRepository.save(p);
            productRepository.save(Product.builder().name("Smart Phone").price(1290).quantity(20).build());
            productRepository.save(Product.builder().name("Printer").price(12000).quantity(33).build());
            productRepository.findAll().forEach(product->{
                System.out.println(product.toString());
            });

        };
    }
}
