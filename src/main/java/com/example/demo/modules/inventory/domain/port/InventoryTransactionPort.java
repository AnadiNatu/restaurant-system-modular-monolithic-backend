package com.example.demo.modules.inventory.domain.port;

import com.example.demo.modules.inventory.domain.InventoryTransaction;
import com.example.demo.modules.inventory.domain.enums.InventoryTransactionType;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public interface InventoryTransactionPort {
    InventoryTransaction save(InventoryTransaction transaction);

    List<InventoryTransaction> findByInventoryItemId(Long inventoryItemId);

    BigDecimal sumCostByTypeBetween(InventoryTransactionType type, LocalDateTime from, LocalDateTime to);
}