package com.bsl.controller;

import com.bsl.service.ProductService;
import com.bsl.model.dto.ProductDtos.CreateProductRequest;
import com.bsl.model.dto.ProductDtos.UpdateProductRequest;
import com.bsl.model.dto.ProductDtos.ProductResponse;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@Tag(name = "Products", description = "CRUD operations for products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "List all products", description = "Returns all products")
    public List<ProductResponse> list() {
        return service.list();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get product by ID", description = "Fetch a single product by its ID")
    @ApiResponse(responseCode = "404", description = "Product not found")
    public ProductResponse get(
            @PathVariable @Parameter(description = "Product ID") Long id) {
        return service.get(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create product", description = "Creates a new product")
    @ApiResponse(responseCode = "409", description = "Duplicate product name")
    public ProductResponse create(@Valid @RequestBody CreateProductRequest req) {
        return service.create(req);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update product", description = "Updates fields of an existing product")
    @ApiResponse(responseCode = "404", description = "Product not found")
    public ProductResponse update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateProductRequest req) {
        return service.update(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete product", description = "Deletes a product by ID")
    @ApiResponse(responseCode = "404", description = "Product not found")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}

