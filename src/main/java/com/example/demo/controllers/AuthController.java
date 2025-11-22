package com.example.demo.controllers;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.User;
import com.example.demo.service.UserService;

import java.util.*;
import java.util.stream.Collectors;

@Controller
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/login")
    public String loginForm(HttpSession session) {
        session.invalidate();
        return "login";
    }

    @PostMapping("/login")
    public String validarLogin(@RequestParam String usuario,
                               @RequestParam String contrasena,
                               Model model,
                               HttpServletRequest request) {

        var opt = userService.buscarPorUsuario(usuario);

        if (opt.isEmpty() || !userService.validarContrasena(opt.get(), contrasena)) {
            model.addAttribute("error", "Usuario o contraseña incorrectos.");
            return "login";
        }

        User u = opt.get();
        HttpSession session = request.getSession();
        session.setAttribute("preUsuario", usuario);

        // Seleccionar pregunta aleatoria (1-4)
        int preguntaIndex = seleccionarPreguntaAleatoria();
        session.setAttribute("preguntaIndex", preguntaIndex);
        
        String preguntaSeleccionada = obtenerPregunta(u, preguntaIndex);
        model.addAttribute("pregunta", preguntaSeleccionada);
        model.addAttribute("nombreUsuario", usuario.toUpperCase());

        return "verificar";
    }

    @PostMapping("/verificar")
    public String verificarSeguridad(@RequestParam String respuesta,
                                     @RequestParam(required = false) String iconoSeleccionado,
                                     HttpServletRequest request,
                                     Model model) {

        HttpSession session = request.getSession(false);
        if (session == null) {
            return "redirect:/login";
        }

        String usuario = (String) session.getAttribute("preUsuario");
        Integer preguntaIndex = (Integer) session.getAttribute("preguntaIndex");
        
        if (usuario == null || preguntaIndex == null) {
            return "redirect:/login";
        }

        User u = userService.buscarPorUsuario(usuario).orElse(null);
        if (u == null) {
            return "redirect:/login";
        }

        // Validar respuesta según el índice de pregunta
        boolean respuestaValida = userService.validarRespuesta(u, respuesta, preguntaIndex);
        
        // Validar icono
        boolean iconoValido = iconoSeleccionado != null && u.getIcono().equals(iconoSeleccionado);

        if (!respuestaValida || !iconoValido) {
            model.addAttribute("error", "La respuesta o el icono no coinciden. Intente nuevamente.");
            model.addAttribute("pregunta", obtenerPregunta(u, preguntaIndex));
            model.addAttribute("nombreUsuario", usuario.toUpperCase());
            
            List<String> todosIconos = Arrays.asList(
                "faro", "basurero", "avion", "balon", "microscopio",
                "microfono", "corazon", "mariposa", "llave", "paloma"
            );
            Collections.shuffle(todosIconos);
            model.addAttribute("iconos", todosIconos);
            
            return "verificar";
        }

        // Crear autenticación
        List<SimpleGrantedAuthority> authorities = u.getRoles().stream()
                .map(r -> new SimpleGrantedAuthority("ROLE_" + r.name()))
                .collect(Collectors.toList());

        UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(
                usuario,
                null,
                authorities
        );

        SecurityContext securityContext = SecurityContextHolder.createEmptyContext();
        securityContext.setAuthentication(auth);
        SecurityContextHolder.setContext(securityContext);

        session.setAttribute(
                HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY,
                securityContext
        );

        session.removeAttribute("preUsuario");
        session.removeAttribute("preguntaIndex");

        return "redirect:/cuenta";
    }

    @GetMapping("/logout")
    public String logout(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        SecurityContextHolder.clearContext();
        return "redirect:/login";
    }

    /**
     * Selecciona aleatoriamente el índice de una pregunta (1-4)
     */
    private int seleccionarPreguntaAleatoria() {
        Random random = new Random();
        return random.nextInt(4) + 1; // Retorna 1, 2, 3 o 4
    }

    /**
     * Obtiene la pregunta según el índice
     */
    private String obtenerPregunta(User user, int index) {
        switch (index) {
            case 1:
                return user.getPreguntaSeguridad() != null ? user.getPreguntaSeguridad() : "Pregunta no configurada";
            case 2:
                return user.getPreguntaSeguridad2() != null ? user.getPreguntaSeguridad2() : "Pregunta no configurada";
            case 3:
                return user.getPreguntaSeguridad3() != null ? user.getPreguntaSeguridad3() : "Pregunta no configurada";
            case 4:
                return user.getPreguntaSeguridad4() != null ? user.getPreguntaSeguridad4() : "Pregunta no configurada";
            default:
                return user.getPreguntaSeguridad();
        }
    }
}