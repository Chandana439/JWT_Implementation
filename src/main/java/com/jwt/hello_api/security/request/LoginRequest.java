package com.jwt.hello_api.security.request;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public final class LoginRequest {
    private final String username;
    private final String password;
}
