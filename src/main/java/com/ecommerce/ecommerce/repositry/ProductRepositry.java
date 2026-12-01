package com.ecommerce.ecommerce.repositry;

import com.ecommerce.ecommerce.entity.Products;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepositry extends JpaRepository<Products,Long> {
}
