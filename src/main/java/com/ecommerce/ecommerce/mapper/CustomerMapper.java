package com.ecommerce.ecommerce.mapper;

import com.ecommerce.ecommerce.dto.requestDto.CustomerRequestDTO;
import com.ecommerce.ecommerce.dto.responseDto.CustomerResponseDTO;
import com.ecommerce.ecommerce.entity.Customers;

public class CustomerMapper {

    // Convert Request DTO into Entity
    public static Customers toEntity(CustomerRequestDTO dto) {

        Customers customer = new Customers();

        customer.setName(dto.getName());
        customer.setEmail(dto.getEmail());
        customer.setPhone(dto.getPhone());

        return customer;
    }

    // Convert Entity into Response DTO
    public static CustomerResponseDTO toResponseDTO(Customers customer) {

        CustomerResponseDTO dto = new CustomerResponseDTO();

        dto.setId(customer.getId());
        dto.setName(customer.getName());
        dto.setEmail(customer.getEmail());
        dto.setPhone(customer.getPhone());
        dto.setCreatedAt(customer.getCreatedAt());

        return dto;
    }
}
