package com.example.app.seguridad;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins="*")
public class AuthController {

    private final AuthService authService;

    // SIN sesión, SIN interceptor: solo valida y responde 200/401
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest req){
        return authService.validar(req.getUsuario(), req.getClave())
                ? ResponseEntity.ok("OK")
                : ResponseEntity.status(401).body("Usuario o clave incorrectos");
    }
}
