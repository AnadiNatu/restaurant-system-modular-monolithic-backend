package com.example.demo.modules.customer.api;

import java.util.Optional;

public interface CustomerApi {
    Optional<CustomerView> findById(Long id);
    void recordVisit(Long id);
    long countAll();
}