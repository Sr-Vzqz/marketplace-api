package com.alex.marketplace.dto.response;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderItemResponse {
    private Long id;
    private ProductResponse product;
    private int quantity;
    private BigDecimal priceAtPurchase;
}
