package com.example.demo.modules.inventory.api;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public interface InventoryApi {
    long countItems();
    long countLowStock();
    BigDecimal totalCostBetween(LocalDateTime from, LocalDateTime to);
}