package com.example.demo.initializer;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import com.example.demo.dao.UserRepository;
import com.example.demo.entity.Account;
import com.example.demo.entity.Rol;
import com.example.demo.entity.User;

import java.math.BigDecimal;
import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepo;
    private final BCryptPasswordEncoder encoder;

    public DataInitializer(UserRepository userRepo, BCryptPasswordEncoder encoder) {
        this.userRepo = userRepo;
        this.encoder = encoder;
    }

    @Override
    public void run(String... args) throws Exception {

        // Si ya existe al menos un usuario, no inicializar
        if (userRepo.count() > 0) return;

        // Crear 4 usuarios
        User user1 = crearUsuario(
            "juan",
            "Password123!",
            "faro",
            new String[]{
                "¿Cuál es el nombre de tu mascota?",
                "¿Cuál es tu color favorito?",
                "¿Cuál es tu ciudad natal?",
                "¿Cuál fue tu primer colegio?"
            },
            new String[]{"firulais","azul","Quito","San José"},
            new BigDecimal("1500.50"),
            "USD",
            "01/11 Depósito 500\n05/11 Retiro 100\n10/11 Pago servicio 50"
        );

        User user2 = crearUsuario(
            "maria",
            "Password123!",
            "estrella",
            new String[]{
                "¿Nombre de tu mejor amiga?",
                "¿Nombre de tu primer perro?",
                "¿Tu comida favorita?",
                "¿Primer viaje que recuerdas?"
            },
            new String[]{"Ana","Toby","Pizza","Galápagos"},
            new BigDecimal("2300.00"),
            "USD",
            "02/11 Depósito 1000\n06/11 Retiro 200"
        );

        User user3 = crearUsuario(
            "pedro",
            "Password123!",
            "sol",
            new String[]{
                "¿Nombre de tu primera mascota?",
                "¿Color favorito?",
                "¿Nombre de tu papá?",
                "¿Ciudad de nacimiento?"
            },
            new String[]{"Rex","Rojo","Carlos","Guayaquil"},
            new BigDecimal("800.75"),
            "USD",
            "03/11 Depósito 500\n07/11 Retiro 50"
        );

        User user4 = crearUsuario(
            "luisa",
            "Password123!",
            "luna",
            new String[]{
                "¿Nombre de tu hermana?",
                "¿Comida favorita?",
                "¿Deporte favorito?",
                "¿Primer trabajo?"
            },
            new String[]{"Carla","Sushi","Fútbol","McDonalds"},
            new BigDecimal("1200.30"),
            "USD",
            "04/11 Depósito 700\n08/11 Retiro 100"
        );

        userRepo.saveAll(Set.of(user1, user2, user3, user4));
    }

    private User crearUsuario(String usuario, String password, String icono,
                              String[] preguntas, String[] respuestas,
                              BigDecimal saldo, String moneda, String movimientos) {
        User user = new User();
        user.setUsuario(usuario);
        user.setContrasena(encoder.encode(password));
        user.setRoles(Set.of(Rol.ROLE_USER));
        user.setIcono(icono);

        // Asignar preguntas de seguridad
        user.setPreguntaSeguridad(preguntas[0]);
        user.setRespuestaSeguridadHash(encoder.encode(respuestas[0]));
        user.setPreguntaSeguridad2(preguntas[1]);
        user.setRespuestaSeguridadHash2(encoder.encode(respuestas[1]));
        user.setPreguntaSeguridad3(preguntas[2]);
        user.setRespuestaSeguridadHash3(encoder.encode(respuestas[2]));
        user.setPreguntaSeguridad4(preguntas[3]);
        user.setRespuestaSeguridadHash4(encoder.encode(respuestas[3]));

        // Crear cuenta
        Account cuenta = new Account();
        cuenta.setUsuario(user);
        cuenta.setSaldo(saldo);
        cuenta.setMoneda(moneda);
        cuenta.setMovimientos(movimientos);

        user.setCuenta(cuenta);

        return user;
    }
}
