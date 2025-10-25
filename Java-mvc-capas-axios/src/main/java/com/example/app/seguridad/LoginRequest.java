package com.example.app.seguridad;

import lombok.Data;

@Data
public class LoginRequest {
    private String usuario;
    private String clave;
}
