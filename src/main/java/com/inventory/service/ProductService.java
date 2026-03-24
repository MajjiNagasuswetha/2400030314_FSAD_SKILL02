package com.inventory.service;

import com.inventory.model.Product;
import com.inventory.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repo;

    public Product save(Product product) {
        return repo.save(product);
    }

    public List<Product> getAll() {
        return repo.findAll();
    }

    public Product getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Product update(Long id, Product p) {
        Product product = repo.findById(id).orElse(null);
        if (product != null) {
            product.setName(p.getName());
            product.setDescription(p.getDescription());
            product.setPrice(p.getPrice());
            product.setQuantity(p.getQuantity());
            return repo.save(product);
        }
        return null;
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}