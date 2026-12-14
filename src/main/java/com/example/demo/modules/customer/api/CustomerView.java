package com.example.demo.modules.customer.api;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class CustomerView {
    Long id;
    String name;
    String email;
    String phone;
    String customerType;
    String gstNumber;
}