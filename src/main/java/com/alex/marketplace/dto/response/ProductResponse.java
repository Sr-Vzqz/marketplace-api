package com.alex.marketplace.dto.response;

import com.alex.marketplace.entity.Category;
import com.alex.marketplace.entity.User;
import lombok.*;

import java.math.BigDecimal;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class ProductResponse {

    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private int stock;
    private boolean active;
    private UserResponse seller;
    private CategoryResponse category;
}
