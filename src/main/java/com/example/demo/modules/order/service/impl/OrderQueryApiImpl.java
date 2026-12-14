package com.example.demo.modules.order.service.impl;

import com.example.demo.modules.order.api.OrderFinancialView;
import com.example.demo.modules.order.api.OrderQueryApi;
import com.example.demo.modules.order.domain.Order;
import com.example.demo.modules.order.domain.enums.OrderStatus;
import com.example.demo.modules.order.domain.port.OrderPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
class OrderQueryApiImpl implements OrderQueryApi {

    private final OrderPort orderPort;

    @Override
    public BigDecimal revenueBetween(LocalDateTime from, LocalDateTime to) {
        BigDecimal revenue = orderPort.getTotalRevenueBetween(from, to);
        return revenue != null ? revenue : BigDecimal.ZERO;
    }

    @Override
    public long countBetween(LocalDateTime from, LocalDateTime to) {
        return orderPort.findBetween(from, to).size();
    }

    @Override
    public long countByStatus(String status) {
        return orderPort.findByStatus(OrderStatus.valueOf(status)).size();
    }

    @Override
    public List<OrderFinancialView> findBilledBetween(LocalDateTime from, LocalDateTime to) {
        return orderPort.findBetween(from, to).stream()
                .filter(o -> o.getStatus() == OrderStatus.BILLED)
                .map(this::toView)
                .collect(Collectors.toList());
    }

    private OrderFinancialView toView(Order o) {
        return OrderFinancialView.builder()
                .id(o.getId())
                .subtotal(o.getSubtotal())
                .discountAmount(o.getDiscountAmount())
                .taxAmount(o.getTaxAmount())
                .totalAmount(o.getTotalAmount())
                .cgstAmount(o.getCgstAmount())
                .sgstAmount(o.getSgstAmount())
                .igstAmount(o.getIgstAmount())
                .build();
    }
}