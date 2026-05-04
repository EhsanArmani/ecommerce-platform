package de.ehsan.catalog_service.product;

import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public Product create(CreateProductRequest req) {
        validateRequest(req);

        return repo.save(new Product(
                req.name().trim(),
                req.price(),
                req.category().trim()
        ));
    }

    public List<Product> list() {
        return repo.findAll();
    }

    public Page<Product> list(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return repo.findAll(pageable);
    }

    public Product getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    public Product update(Long id, UpdateProductRequest req) {
        validateRequest(req);

        Product product = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        product.setName(req.name().trim());
        product.setPrice(req.price());
        product.setCategory(req.category().trim());

        return product;
    }

    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new RuntimeException("Product not found");
        }

        repo.deleteById(id);
    }

    private void validateRequest(CreateProductRequest req) {
        if (req == null || req.name() == null || req.name().isBlank()
                || req.price() == null
                || req.category() == null || req.category().isBlank()) {
            throw new IllegalArgumentException("name, price und category sind Pflichtfelder");
        }
    }

    private void validateRequest(UpdateProductRequest req) {
        if (req == null || req.name() == null || req.name().isBlank()
                || req.price() == null
                || req.category() == null || req.category().isBlank()) {
            throw new IllegalArgumentException("name, price und category sind Pflichtfelder");
        }
    }
}