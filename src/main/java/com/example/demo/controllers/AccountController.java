package com.example.demo.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.demo.dao.AccountRepository;
import com.example.demo.service.UserService;
import java.security.Principal;

@Controller
public class AccountController {

    private final UserService userService;
    private final AccountRepository accountRepo;

    public AccountController(UserService userService, AccountRepository accountRepo) {
        this.userService = userService;
        this.accountRepo = accountRepo;
    }

    @GetMapping("/cuenta")
    public String cuenta(Principal principal, Model model) {

        var usuario = userService.buscarPorUsuario(principal.getName()).orElse(null);
        var cuenta = accountRepo.findByUsuario(usuario).orElse(null);

        model.addAttribute("usuario", usuario);
        model.addAttribute("cuenta", cuenta);

        return "cuenta";
    }
}
