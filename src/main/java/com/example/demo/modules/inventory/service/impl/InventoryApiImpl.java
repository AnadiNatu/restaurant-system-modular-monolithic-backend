package com.example.demo.modules.inventory.service.impl;

import com.example.demo.modules.inventory.api.InventoryApi;
import com.example.demo.modules.inventory.domain.port.InventoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class InventoryApiImpl implements InventoryApi {
    private final InventoryPort inventoryPort;

    @Override
    public long countItems() {
        return inventoryPort.findAll().size();
    }

    @Override
    public long countLowStock() {
        return inventoryPort.findLowStock().size();
    }

    @Override
    public BigDecimal totalCostBetween(LocalDateTime from, LocalDateTime to) {
        BigDecimal cost = inventoryPort.getTotalCostBetween(from, to);
        return cost != null ? cost : BigDecimal.ZERO;
    }
}