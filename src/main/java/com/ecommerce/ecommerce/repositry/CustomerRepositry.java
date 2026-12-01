package com.ecommerce.ecommerce.repositry;

import com.ecommerce.ecommerce.entity.Customers;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepositry extends JpaRepository<Customers,Long> {

    Boolean existsByEmail(String emailId);
}
