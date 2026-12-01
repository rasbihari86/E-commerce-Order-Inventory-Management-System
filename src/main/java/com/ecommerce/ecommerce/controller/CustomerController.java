package com.ecommerce.ecommerce.controller;

import com.ecommerce.ecommerce.dto.requestDto.CustomerRequestDTO;
import com.ecommerce.ecommerce.dto.responseDto.CustomerResponseDTO;
import com.ecommerce.ecommerce.entity.Customers;
import com.ecommerce.ecommerce.service.CustomerService;
import com.ecommerce.ecommerce.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
    public CustomerService customerService;


    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;

    }
     // Customers save
    @PostMapping
    public ResponseEntity<CustomerResponseDTO> createCustomer( @Valid  @RequestBody CustomerRequestDTO dto){
        CustomerResponseDTO customer = customerService.saveCustomer(dto);
        return ResponseEntity.ok(customer);

    }
    // get all customers
    @GetMapping
    public ResponseEntity<List<CustomerResponseDTO>> getAllCustomers(){
        List<CustomerResponseDTO> customers = customerService.getAllCustomers();
        return ResponseEntity.ok(customers);
    }
    // get customers by id
    @GetMapping("/{id}")
    public  ResponseEntity<CustomerResponseDTO> getCustomers (@PathVariable Long id){
        CustomerResponseDTO customers = customerService.getCustomerById(id);
        return  ResponseEntity.ok(customers);

    }


    @PutMapping("/{id}")
    public ResponseEntity<CustomerResponseDTO> updateCustomer(
            @PathVariable Long id,
            @Valid @RequestBody CustomerRequestDTO dto) {

        return ResponseEntity.ok(customerService.updateCustomer(id, dto));
    }

    @DeleteMapping("/{id}")
    public  ResponseEntity<String> deleteCustomer(@PathVariable Long id) {

        customerService.deleteCustomer(id);

        return ResponseEntity.ok("Customer deleted successfully");
    }




}
