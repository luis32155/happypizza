package com.pizza.authusersms.expose.web;

import lombok.Data;

@Data
public class LoginRequest {
    private String email;
    private String password;
}
