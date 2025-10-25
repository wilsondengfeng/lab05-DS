package com.example.app.seguridad;

import com.example.app.usuarios.Usuario;
import com.example.app.usuarios.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UsuarioRepository repo;

    public boolean validar(String login, String clave){
        return repo.findByLoginAndClave(login, clave).isPresent();
    }
}
