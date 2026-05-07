package com.alex.marketplace.dto.response;

import com.alex.marketplace.enums.UserRole;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserResponse {

    private Long id;
    private String email;
    private String name;
    private UserRole role;
    private boolean active;
}
