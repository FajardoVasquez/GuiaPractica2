package com.example.demo.service;

import com.example.demo.dao.UserRepository;
import com.example.demo.entity.User;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepo;
    private final BCryptPasswordEncoder encoder;

    public UserService(UserRepository userRepo, BCryptPasswordEncoder encoder) {
        this.userRepo = userRepo;
        this.encoder = encoder;
    }

    public Optional<User> buscarPorUsuario(String usuario) {
        return userRepo.findByUsuario(usuario);
    }

    public boolean validarContrasena(User user, String contrasena) {
        return encoder.matches(contrasena, user.getContrasena());
    }

    public boolean validarRespuesta(User user, String respuesta) {
        return encoder.matches(respuesta.toLowerCase().trim(), user.getRespuestaSeguridadHash());
    }

    // ========== MÉTODOS NUEVOS ==========
    
    /**
     * Valida la respuesta según el índice de la pregunta (1-4)
     */
    public boolean validarRespuesta(User user, String respuesta, int preguntaIndex) {
        String hashAlmacenado = obtenerHashRespuesta(user, preguntaIndex);
        
        if (hashAlmacenado == null || hashAlmacenado.isEmpty()) {
            return false;
        }
        
        return encoder.matches(respuesta.toLowerCase().trim(), hashAlmacenado);
    }

    /**
     * Obtiene el hash de la respuesta según el índice
     */
    private String obtenerHashRespuesta(User user, int index) {
        switch (index) {
            case 1:
                return user.getRespuestaSeguridadHash();
            case 2:
                return user.getRespuestaSeguridadHash2();
            case 3:
                return user.getRespuestaSeguridadHash3();
            case 4:
                return user.getRespuestaSeguridadHash4();
            default:
                return user.getRespuestaSeguridadHash();
        }
    }
}