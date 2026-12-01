package com.ecommerce.ecommerce.service;

import com.ecommerce.ecommerce.dto.requestDto.CustomerRequestDTO;
import com.ecommerce.ecommerce.dto.responseDto.CustomerResponseDTO;
import com.ecommerce.ecommerce.entity.Customers;
import com.ecommerce.ecommerce.exception.DuplicateResourceFoundException;
import com.ecommerce.ecommerce.exception.ResourceNotFoundException;
import com.ecommerce.ecommerce.mapper.CustomerMapper;
import com.ecommerce.ecommerce.repositry.CustomerRepositry;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CustomerService {
    public CustomerRepositry customerRepositry;
    public  CustomerService(CustomerRepositry customerRepositry){
        this.customerRepositry = customerRepositry;

    }

    // create

    public CustomerResponseDTO saveCustomer(CustomerRequestDTO dto) {
        Customers customer = CustomerMapper.toEntity(dto);

        if(existsByEmail(customer)){
            throw new DuplicateResourceFoundException("Student with email " + customer.getEmail()
                    + " already exists");
        }

        Customers savedCustomer = customerRepositry.save(customer);

        return CustomerMapper.toResponseDTO(savedCustomer);
    }

    public List<CustomerResponseDTO> getAllCustomers() {
        List<Customers> customers = customerRepositry.findAll();

        return customers.stream()
                .map(CustomerMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    public CustomerResponseDTO getCustomerById(Long id) {
        Customers customer = customerRepositry.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        return CustomerMapper.toResponseDTO(customer);
    }


    public CustomerResponseDTO updateCustomer(Long id, CustomerRequestDTO dto) {

        Customers existingCustomer = customerRepositry.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        existingCustomer.setName(dto.getName());
        existingCustomer.setEmail(dto.getEmail());
        existingCustomer.setPhone(dto.getPhone());

        Customers updatedCustomer = customerRepositry.save(existingCustomer);

        return CustomerMapper.toResponseDTO(updatedCustomer);
    }

    public void deleteCustomer(Long id) {

        Customers customer = customerRepositry.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        customerRepositry.delete(customer);
    }
    public boolean existsByEmail(Customers customers){
        return  customerRepositry.existsByEmail(customers.getEmail());
    }


}
