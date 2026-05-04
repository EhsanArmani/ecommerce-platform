package de.ehsan.catalog_service.product;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponse create(@Valid @RequestBody CreateProductRequest req) {
        var saved = service.create(req);
        return ProductResponse.from(saved);
    }

    @GetMapping
    public List<ProductResponse> list() {
        return service.list().stream().map(ProductResponse::from).toList();
    }

    @GetMapping("/{id}")
    public ProductResponse getById(@PathVariable Long id) {
        return ProductResponse.from(service.getById(id));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @PutMapping("/{id}")
    public ProductResponse update(@PathVariable Long id,
                                               @Valid @RequestBody UpdateProductRequest req) {

        return ProductResponse.from(service.update(id, req));
    }

    @GetMapping("/paged")
    public Map<String, Object> listPaged(
            @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size) {

        var result = service.list(page, size);

        return Map.of(
                "content", result.getContent().stream().map(ProductResponse::from).toList(),
                "page", result.getNumber(),
                "size", result.getSize(),
                "totalElements", result.getTotalElements()
        );
    }
}