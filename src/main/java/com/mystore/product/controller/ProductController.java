package com.mystore.product.controller;
import com.mystore.product.entity.Product;
import com.mystore.product.repository.ProductRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/products")
public class ProductController {
  private final ProductRepository repo;
  public ProductController(ProductRepository r){this.repo=r;}
  @GetMapping
  public List<Product> list(){return repo.findAll();}
  @PostMapping
  public Product create(@RequestBody Product p){return repo.save(p);}
  @GetMapping("/{id}")
  public ResponseEntity<?> get(@PathVariable Long id){return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());}
  @PutMapping("/{id}")
  public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Product p){
    return repo.findById(id).map(existing -> {
      existing.setName(p.getName()); existing.setDescription(p.getDescription());
      existing.setPrice(p.getPrice()); existing.setStock(p.getStock());
      return ResponseEntity.ok(repo.save(existing));
    }).orElse(ResponseEntity.notFound().build());
  }
}
