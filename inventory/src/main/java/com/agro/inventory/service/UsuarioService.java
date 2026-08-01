package com.agro.inventory.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.agro.inventory.model.Usuario;
import com.agro.inventory.repository.UsuarioRepository;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    // Lógica para registrar un usuario nuevo
    public Usuario registrar(Usuario usuario) {
        Optional<Usuario> existente = usuarioRepository.findByEmail(usuario.getEmail());
        if (existente.isPresent()) {
            throw new RuntimeException("El correo ya está registrado en el sistema.");
        }
        return usuarioRepository.save(usuario);
    }

    // Lógica para validar las credenciales de inicio de sesión
    public Usuario login(String email, String password) {
        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("El correo electrónico no existe."));
        
        if (!usuario.getPassword().equals(password)) {
            throw new RuntimeException("La contraseña ingresada es incorrectA.");
        }
        return usuario;
    }
}
