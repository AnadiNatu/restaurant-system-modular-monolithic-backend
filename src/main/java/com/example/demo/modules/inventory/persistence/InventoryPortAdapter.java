package com.example.demo.modules.inventory.persistence;

import com.example.demo.modules.inventory.domain.InventoryItem;
import com.example.demo.modules.inventory.domain.enums.InventoryTransactionType;
import com.example.demo.modules.inventory.domain.port.InventoryPort;
import com.example.demo.modules.inventory.persistence.mapper.InventoryMapper;
import com.example.demo.modules.inventory.persistence.repository.InventoryRepository;
import com.example.demo.modules.inventory.persistence.repository.InventoryTransactionRepository;
import com.example.demo.shared.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class InventoryPortAdapter implements InventoryPort {
    private final InventoryRepository repository;
    private final InventoryTransactionRepository transactionRepository;
    private final InventoryMapper mapper;

    @Override
    public InventoryItem save(InventoryItem item) {
        return mapper.toDomain(repository.save(mapper.toEntity(item)));
    }

    @Override
    public Optional<InventoryItem> findById(Long id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<InventoryItem> findAll() {
        return repository.findAll().stream().map(mapper::toDomain).collect(Collectors.toList());
    }

    @Override
    public List<InventoryItem> findLowStock() {
        return repository.findLowStockItems().stream().map(mapper::toDomain).collect(Collectors.toList());
    }

    @Override
    public BigDecimal getTotalCostBetween(LocalDateTime from, LocalDateTime to) {
        return transactionRepository.sumCostByTypeBetween(
                InventoryTransactionType.CONSUMPTION,
                from,
                to
        );
    }

    @Override
    public Optional<InventoryItem> findByIdForUpdate(Long id) {
        return repository.findByIdForUpdate(id).map(mapper::toDomain);
    }

    @Override
    public void deleteById(Long id) {
        if (!repository.existsById(id)) throw new ResourceNotFoundException("InventoryItem", "id", id);
        repository.deleteById(id);
    }
}