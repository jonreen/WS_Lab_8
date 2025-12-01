package com.ubana.Lab_7.service;

import com.ubana.Lab_7.model.Product;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ProductService {

    private final Map<Long, Product> productMap = new HashMap<>();
    private long idCounter = 1;

    // --- Methods used by GraphQL controller (findAll/findById/save/update/deleteById) ---

    // GET ALL (GraphQL)
    public List<Product> findAll() {
        return new ArrayList<>(productMap.values());
    }

    // FIND BY ID (GraphQL)
    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(productMap.get(id));
    }

    // SAVE (GraphQL)
    public Product save(Product product) {
        product.setId(idCounter++);
        productMap.put(product.getId(), product);
        return product;
    }

    // UPDATE (GraphQL) - returns Optional
    public Optional<Product> update(Long id, Product updatedData) {
        Product existing = productMap.get(id);
        if (existing == null) {
            return Optional.empty();
        }
        existing.setName(updatedData.getName());
        existing.setPrice(updatedData.getPrice());
        return Optional.of(existing);
    }

    // DELETE BY ID (GraphQL)
    public Boolean deleteById(Long id) {
        return productMap.remove(id) != null;
    }

    // --- Methods used by REST controller (getAllProducts/getProductById/addProduct/updateProduct/deleteProduct) ---
    // These simply delegate to the GraphQL-style methods so both controllers work.

    // GET ALL (REST)
    public List<Product> getAllProducts() {
        return findAll();
    }

    // GET BY ID (REST) — return null if not found to match controller's usage
    public Product getProductById(Long id) {
        return findById(id).orElse(null);
    }

    // ADD PRODUCT (REST)
    public Product addProduct(Product product) {
        return save(product);
    }

    // UPDATE PRODUCT (REST) — returns updated Product or null if not found
    public Product updateProduct(Long id, Product product) {
        return update(id, product).orElse(null);
    }

    // DELETE PRODUCT (REST)
    public boolean deleteProduct(Long id) {
        return deleteById(id);
    }
}
