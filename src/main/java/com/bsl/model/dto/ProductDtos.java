package com.bsl.model.dto;

import java.math.BigDecimal;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ProductDtos {

    public static class CreateProductRequest {
        @NotBlank @Size(max = 150)
        public String name;

        @Size(max = 500)
        public String description;

        public BigDecimal price;
    }

    public static class UpdateProductRequest {
        @NotBlank @Size(max = 150)
        public String name;

        @Size(max = 500)
        public String description;

        public BigDecimal price;
    }

    public static class ProductResponse {
        public Long id;
        public String name;
        public String description;
        public BigDecimal price;
        public String createdAt;
        public String updatedAt;
    }
}

