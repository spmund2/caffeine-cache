package com.bsl.service;

import com.bsl.model.Product;
import com.bsl.repo.ProductRepository;
import com.bsl.model.dto.ProductDtos.CreateProductRequest;
import com.bsl.model.dto.ProductDtos.UpdateProductRequest;
import com.bsl.model.dto.ProductDtos.ProductResponse;

import com.bsl.exception.DuplicateProductNameException;
import com.bsl.exception.ProductNotFoundException;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@Transactional
public class ProductService {

    private final ProductRepository repo;
    private static final DateTimeFormatter ISO = DateTimeFormatter.ISO_INSTANT;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public List<ProductResponse> list() {
        return repo.findAll().stream().map(this::toResponse).toList();
    }

    @Cacheable(cacheNames = "product", key = "#id")
    public ProductResponse get(Long id) {
        var p = repo.findById(id).orElseThrow(() -> new ProductNotFoundException(id));
        return toResponse(p);
    }

    @CachePut(cacheNames = "product", key = "#result.id")
    public ProductResponse create(CreateProductRequest req) {
        if (repo.existsByName(req.name)) {
            throw new DuplicateProductNameException(req.name);
        }
        var p = new Product();
        p.setName(req.name);
        p.setDescription(req.description);
        p.setPrice(req.price);
        var saved = repo.save(p);
        return toResponse(saved);
    }

    @CachePut(cacheNames = "product", key = "#id")
    public ProductResponse update(Long id, UpdateProductRequest req) {
        var p = repo.findById(id).orElseThrow(() -> new ProductNotFoundException(id));
        p.setName(req.name);
        p.setDescription(req.description);
        p.setPrice(req.price);
        var saved = repo.save(p);
        return toResponse(saved);
    }

    @CacheEvict(cacheNames = "product", key = "#id")
    public void delete(Long id) {
        var p = repo.findById(id).orElseThrow(() -> new ProductNotFoundException(id));
        repo.delete(p);
    }

    private ProductResponse toResponse(Product p) {
        var r = new ProductResponse();
        r.id = p.getId();
        r.name = p.getName();
        r.description = p.getDescription();
        r.price = p.getPrice();
        r.createdAt = ISO.format(p.getCreatedAt());
        r.updatedAt = ISO.format(p.getUpdatedAt());
        return r;
    }
}

