package com.alex.marketplace.dto.response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class AuthResponse {
    private String accessToken;
    private String refreshToken;
}
