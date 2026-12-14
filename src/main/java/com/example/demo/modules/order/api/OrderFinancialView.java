package com.example.demo.modules.order.api;

import lombok.Builder;
import lombok.Value;

import java.math.BigDecimal;

@Value
@Builder
public class OrderFinancialView {
    Long id;
    BigDecimal subtotal;
    BigDecimal discountAmount;
    BigDecimal taxAmount;
    BigDecimal totalAmount;
    BigDecimal cgstAmount;
    BigDecimal sgstAmount;
    BigDecimal igstAmount;
}