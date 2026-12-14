package com.example.demo.modules.customer.service;

import com.example.demo.modules.customer.domain.enums.CustomerType;
import com.example.demo.modules.customer.dto.CustomerDto;

import java.util.List;

public interface CustomerService {
    CustomerDto.Response create(CustomerDto.CreateRequest request);
    CustomerDto.Response update(Long id, CustomerDto.UpdateRequest request);
    CustomerDto.Response getById(Long id);
    List<CustomerDto.Response> getAll();
    List<CustomerDto.Response> getByType(CustomerType type);
    void delete(Long id);
}
