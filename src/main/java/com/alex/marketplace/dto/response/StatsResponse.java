package com.alex.marketplace.dto.response;

import com.alex.marketplace.enums.OrderStatus;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StatsResponse {
    private BigDecimal totalSales;
    private Map<OrderStatus, Long> ordersByStatus;
    private List<ProductResponse> mostSoldProducts;
}
