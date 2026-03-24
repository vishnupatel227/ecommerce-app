package com.app.controller;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import com.app.repository.ProductRepository;
import com.app.model.Product;

@RestController
@RequestMapping("/products")
@CrossOrigin
public class ProductController {

 @Autowired
 private ProductRepository repo;

 @GetMapping
 public List<Product> getAll(){
   return repo.findAll();
 }

 @PostMapping("/admin")
 public Product add(@RequestBody Product p){
   return repo.save(p);
 }
}
