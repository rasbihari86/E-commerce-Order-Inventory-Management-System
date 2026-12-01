package com.ecommerce.ecommerce.service;



import com.ecommerce.ecommerce.dto.requestDto.ProductRequestDTO;
import com.ecommerce.ecommerce.dto.responseDto.ProductResponseDTO;
import com.ecommerce.ecommerce.entity.Products;
import com.ecommerce.ecommerce.exception.DuplicateResourceFoundException;
import com.ecommerce.ecommerce.exception.ResourceNotFoundException;
import com.ecommerce.ecommerce.mapper.ProductMapper;
import com.ecommerce.ecommerce.repositry.ProductRepositry;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private final ProductRepositry productRepository;

    // Constructor Injection
    public ProductService(ProductRepositry productRepository) {
        this.productRepository = productRepository;
    }

    // Save Product
    public ProductResponseDTO saveProduct(ProductRequestDTO productRequestDTO) {
        if (productRepository.existsByNameIgnoreCase(productRequestDTO.getName())) {
            throw new DuplicateResourceFoundException(
                    "Product already exists with name: " + productRequestDTO.getName());
        }

        Products products = ProductMapper.ReqDtoToEntity(productRequestDTO);
        Products savedProducts = productRepository.save(products);
        return ProductMapper.EntityToResponse(savedProducts);
    }

    // Get All Products
    public List<ProductResponseDTO> getAllProducts() {
        List<Products> products = productRepository.findAll();

        return products.stream()
                .map(ProductMapper::EntityToResponse)
                .collect(Collectors.toList());
    }

    // Get Product By ID
    public ProductResponseDTO getProductById(Long id) {
        Products products =
                productRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        return ProductMapper.EntityToResponse(products);

    }
    // update product by id
    public ProductResponseDTO updateProduct(Long id, ProductRequestDTO updatedProduct) {

        Products existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        if (productRepository.existsByNameIgnoreCaseAndIdNot(updatedProduct.getName(), id)) {
            throw new DuplicateResourceFoundException(
                    "Product already exists with name: " + updatedProduct.getName());
        }

        existingProduct.setName(updatedProduct.getName());
        existingProduct.setDescription(updatedProduct.getDescription());
        existingProduct.setPrice(updatedProduct.getPrice());
        existingProduct.setStockQuantity(updatedProduct.getStockQuantity());
        existingProduct.setActive(updatedProduct.getActive());

        Products savedProducts = productRepository.save(existingProduct);
        return ProductMapper.EntityToResponse(savedProducts);
    }


    public void deleteProductById(Long id){
        Products products = productRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("" +
                "product not found"));
        productRepository.deleteById(id);



    }
}
