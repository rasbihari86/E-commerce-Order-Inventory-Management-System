package com.ecommerce.ecommerce.mapper;

import com.ecommerce.ecommerce.dto.requestDto.ProductRequestDTO;
import com.ecommerce.ecommerce.dto.responseDto.ProductResponseDTO;
import com.ecommerce.ecommerce.entity.Products;

public class ProductMapper {
    // Convert Request DTO into Entity
    public static  Products ReqDtoToEntity(ProductRequestDTO dto){
        Products product = new Products();

        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setStockQuantity(dto.getStockQuantity());
        product.setActive(dto.getActive());

        return product;
    }
    // Convert Entity into Response DTO
    public static ProductResponseDTO EntityToResponse(Products products){
        ProductResponseDTO dto = new ProductResponseDTO();

        dto.setId(products.getId());
        dto.setName(products.getName());
        dto.setDescription(products.getDescription());
        dto.setPrice(products.getPrice());
        dto.setStockQuantity(products.getStockQuantity());
        dto.setActive(products.getActive());
        dto.setCreatedAt(products.getCreatedAt());

        return dto;

    }
}
