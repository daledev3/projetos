package com.example.dv.planeja_api.dominio.usuario;

import com.example.dv.planeja_api.common.exceptions.UnauthorizedException;
import com.example.dv.planeja_api.common.exceptions.ValidationException;
import com.example.dv.planeja_api.common.validation.CampoInvalido;
import com.example.dv.planeja_api.dominio.usuario.dto.AuthResponse;
import com.example.dv.planeja_api.dominio.usuario.dto.LoginForm;
import com.example.dv.planeja_api.dominio.usuario.dto.UsuarioCadastroForm;
import com.example.dv.planeja_api.dominio.usuario.model.UsuarioEntity;
import com.example.dv.planeja_api.security.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthService {

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    @Autowired
    UsuarioRepository usuarioRepository;

    @Autowired
    JwtService jwtService;

    public AuthResponse cadastrar(UsuarioCadastroForm form) {

        if(usuarioRepository.existsByLogin(form.login())) {
            throw new ValidationException(List.of(new CampoInvalido("login", "Login ja cadastrado")));
        }

        String senhaCriptografada = encoder.encode(form.senha());

        UsuarioEntity usuario = new UsuarioEntity();
        usuario.setLogin(form.login());
        usuario.setNome(form.nome());
        usuario.setSenha(senhaCriptografada);

        usuarioRepository.save(usuario);

    return toAuthResponse(usuario);
    }

    public AuthResponse autenticar(LoginForm loginForm) {
        final String mensagem = "Login ou senha invalidos";

        UsuarioEntity usuario = usuarioRepository.findByLogin(loginForm.login()).orElseThrow(() -> new UnauthorizedException(mensagem));

        boolean senhasBatem = encoder.matches(loginForm.senha(), usuario.getSenha());

        if(!senhasBatem) {
            throw new UnauthorizedException(mensagem);
        }

        return toAuthResponse(usuario);
    }

    AuthResponse toAuthResponse(UsuarioEntity usuario) {
        var token = jwtService.gerarToken(usuario);
        var expiraEm = jwtService.getExpirationSeconds();

    return new AuthResponse(
            token,
            "Bearer",
            expiraEm,
            usuario.getNome()
    );
    }
}
