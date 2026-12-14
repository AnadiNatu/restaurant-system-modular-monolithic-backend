package com.example.demo.modules.order.api;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public interface OrderQueryApi {
    BigDecimal revenueBetween(LocalDateTime from, LocalDateTime to);
    long countBetween(LocalDateTime from, LocalDateTime to);
    long countByStatus(String status);
    List<OrderFinancialView> findBilledBetween(LocalDateTime from, LocalDateTime to);
}