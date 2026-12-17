package com.example.dv.planeja_api.dominio.usuario;

import com.example.dv.planeja_api.dominio.usuario.dto.AuthResponse;
import com.example.dv.planeja_api.dominio.usuario.dto.LoginForm;
import com.example.dv.planeja_api.dominio.usuario.dto.UsuarioCadastroForm;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("auth")
public class AuthController {

    @Autowired
    AuthService authService;

    @PostMapping("/signup")
    public AuthResponse cadastrar(@RequestBody @Valid UsuarioCadastroForm form) {
        return authService.cadastrar(form);
    }

    @PostMapping("/signin")
    public AuthResponse autenticar(@RequestBody @Valid LoginForm form) {
        return authService.autenticar(form);
    }
}
