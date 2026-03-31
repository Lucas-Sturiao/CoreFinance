package com.financeapi.controller;

import com.financeapi.config.DataSeeder;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/usuario")
@RequiredArgsConstructor
public class UserController {

    private final DataSeeder dataSeeder;

    /**
     * Chamado pelo frontend logo após o login/cadastro.
     * Garante que o usuário tenha os dados de exemplo na primeira vez.
     */
    @PostMapping("/init")
    public ResponseEntity<Map<String, String>> init(@AuthenticationPrincipal String userId) {
        dataSeeder.seedParaNovoUsuario(userId);
        return ResponseEntity.ok(Map.of("status", "ok", "userId", userId));
    }
}