package com.example.demo.modules.menu.api;

import lombok.Builder;
import lombok.Value;

import java.math.BigDecimal;

@Value
@Builder
public class MenuView {
    Long id;
    String name;
    BigDecimal price;
    String category;
    String taxCategory;
    BigDecimal taxRate;
    Boolean isAvailable;
}