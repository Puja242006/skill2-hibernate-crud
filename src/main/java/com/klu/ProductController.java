package com.klu;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
public class ProductController {

    @Autowired
    ProductRepository repo;

    // INSERT PRODUCT
    @PostMapping("/add")
    public Product addProduct(@RequestBody Product p) {
        return repo.save(p);
    }

    // GET PRODUCT BY ID
    @GetMapping("/product/{id}")
    public Product getProduct(@PathVariable int id) {
        return repo.findById(id).orElse(null);
    }

    // GET ALL PRODUCTS
    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    // UPDATE PRODUCT
    @PutMapping("/update/{id}")
    public Product updateProduct(@PathVariable int id, @RequestBody Product p) {

        Product prod = repo.findById(id).orElse(null);

        prod.setPrice(p.getPrice());
        prod.setQuantity(p.getQuantity());

        return repo.save(prod);
    }

    // DELETE PRODUCT
    @DeleteMapping("/delete/{id}")
    public String deleteProduct(@PathVariable int id) {

        repo.deleteById(id);

        return "Product Deleted Successfully";
    }
}